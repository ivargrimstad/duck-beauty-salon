/*
 * Copyright (c) 2026 Ivar Grimstad
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package ducks.salon.model;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

import java.util.Map;

/** Facts about the salon itself, shown in every page header and footer. */
@Named
@ApplicationScoped
public class Salon implements Flattenable {

    public String getName() { return "Quack & Preen"; }
    public String getTagline() { return "The finest feather salon on the pond, since 1987."; }
    public String getAddress() { return "Lily Pad 7, Mallard Marsh"; }
    public String getHours() { return "Open sunrise to sunset, closed Mondays (pond cleaning day)"; }
    public String getPhone() { return "+47 QUA-CK-QUACK"; }

    @Override
    public Map<String, Object> flatten() {
        return Map.of("name", getName(), "tagline", getTagline(), "address", getAddress(), "hours", getHours());
    }
}
