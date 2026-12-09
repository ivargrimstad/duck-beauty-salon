/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package ducks.salon.engine;

import ducks.salon.model.Salon;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.mvc.Models;
import jakarta.mvc.MvcContext;
import jakarta.mvc.engine.ViewEngine;
import jakarta.mvc.engine.ViewEngineContext;

import java.time.Year;
import java.util.Arrays;
import java.util.List;

/**
 * The models every page needs (salon, navigation, engine switcher, asset URIs, CSRF field),
 * added in one place right before a page is rendered, so controllers only deal with their own data.
 */
@ApplicationScoped
public class CommonModels {

    private static final Html HTML = new Html();

    @Inject
    MvcContext mvc;

    @Inject
    Salon salon;

    @Inject
    EngineRegistry registry;

    @Inject
    RenderStats stats;

    public void populate(ViewEngineContext context, KnownEngine current, String template) {
        Models models = context.getModels();
        String base = mvc.getBasePath();
        String path = currentPath(context);

        models.put("salon", salon);
        models.put("base", base);
        models.put("path", path);
        models.put("year", Year.now().getValue());
        // Jakarta MVC 3.1: static assets live in /WEB-INF/assets/ and are served by Krazo
        models.put("css", mvc.asset("css/salon.css").toString());
        models.put("logo", mvc.asset("img/duck.svg").toString());
        models.put("csrf", new CsrfField(mvc.getCsrf().getName(), mvc.getCsrf().getToken()));
        models.put("esc", HTML);
        models.put("nav", nav(base, path));
        models.put("engine", info(current, current, base, path));
        models.put("engines", registry.available().stream().map(e -> info(e, current, base, path)).toList());
        models.put("template", viewFolder(context) + template);
    }

    /** Every known engine, available or not, for the backstage page. */
    public List<EngineInfo> allEngines(KnownEngine current) {
        String base = mvc.getBasePath();
        return Arrays.stream(KnownEngine.values()).map(e -> info(e, current, base, "backstage")).toList();
    }

    private EngineInfo info(KnownEngine engine, KnownEngine current, String base, String path) {
        return new EngineInfo(engine, registry.isAvailable(engine), engine == current,
                registry.priority(engine.className()),
                base + "/" + path + "?engine=" + engine.key(),
                base + "/?preview=" + engine.key(),
                stats.stat(engine));
    }

    private static List<NavItem> nav(String base, String path) {
        String section = path.contains("/") ? path.substring(0, path.indexOf('/')) : path;
        return List.of(
                new NavItem("Salon", base + "/", section.isEmpty()),
                new NavItem("Book", base + "/book", section.equals("book")),
                new NavItem("Appointments", base + "/appointments", section.equals("appointments")),
                new NavItem("Backstage", base + "/backstage", section.equals("backstage")));
    }

    private static String currentPath(ViewEngineContext context) {
        String path = context.getUriInfo().getPath();
        while (path.startsWith("/")) {
            path = path.substring(1);
        }
        return path;
    }

    private static String viewFolder(ViewEngineContext context) {
        Object folder = context.getConfiguration().getProperty(ViewEngine.VIEW_FOLDER);
        String f = folder == null ? ViewEngine.DEFAULT_VIEW_FOLDER : folder.toString();
        return f.endsWith("/") ? f : f + "/";
    }
}
