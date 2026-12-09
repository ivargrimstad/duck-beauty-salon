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

import java.util.List;
import java.util.Optional;

/** The salon menu: treatments, stylists, species we cater for and the daily time slots. */
@ApplicationScoped
public class Catalog {

    private final List<Treatment> treatments = List.of(
            new Treatment("feather-brushing", "🪶", "Royal Feather Brushing",
                    "All ten thousand feathers brushed one by one with an ethically sourced bristle brush. "
                            + "You will leave gleaming like a freshly polished Pekin.", 45, 12, "Signature"),
            new Treatment("waterproofing", "💧", "Preen-Gland Waterproofing Ritual",
                    "A bespoke blend of preen oil, worked in feather by feather, so the rain rolls right off. "
                            + "Puddle-proof for six weeks, guaranteed.", 60, 18, "Bestseller"),
            new Treatment("beak-polish", "✨", "Beak Buff & Polish",
                    "Buffed to a mirror shine with beeswax and a hint of lemon. Honk with confidence.", 20, 6, null),
            new Treatment("webbed-pedicure", "🦶", "Webbed Foot Pedicure",
                    "A river-pebble scrub, a warm pond soak and a gentle massage between every single web.",
                    30, 9, null),
            new Treatment("tail-sculpt", "🎀", "Tail Feather Sculpting",
                    "From the classic Mallard curl to the avant-garde Muscovy flick. Bring a photo!", 40, 14, "New"),
            new Treatment("mud-spa", "🧖", "Riverbank Mud Spa",
                    "Mineral-rich riverbank mud, a cucumber slice per eye, and absolutely no breadcrumbs "
                            + "until you are finished.", 50, 15, null),
            new Treatment("down-fluff", "☁️", "Down Fluff-Up",
                    "Tumbled in warm summer air until your down is cloud-level fluffy. Ducklings adore it.",
                    25, 7, null),
            new Treatment("quack-coaching", "🎤", "Quack Voice Coaching",
                    "Find your inner honk: breathing exercises and scales from a soft peep to a full-bodied QUACK.",
                    30, 10, "Wellness"));

    private final List<Stylist> stylists = List.of(
            new Stylist("mallardine", "🦆", "Madame Mallardine", "Master Preener",
                    "Forty seasons of brushing. Has groomed three royal swans, who still won't admit it."),
            new Stylist("pierre", "🎨", "Pierre Pékin", "Creative Director, Tail Sculpting",
                    "Trained on the banks of the Seine. Says “coin coin” instead of “quack quack”."),
            new Stylist("eider", "☁️", "Eider Everdown", "Down & Wellness Specialist",
                    "The softest wings in the marsh. Ask for the fluff-up followed by the mud spa."),
            new Stylist("muscovy", "🔬", "Dr. Muscovy", "Beak & Foot Clinician",
                    "Board-certified in beakology. Will gently judge your pond hygiene."));

    private final List<String> species = List.of(
            "Mallard", "Pekin", "Muscovy", "Mandarin", "Eider", "Wood duck", "Indian Runner",
            "Rubber duck (bath edition)");

    private final List<String> slots = List.of(
            "06:30 Sunrise Splash", "10:00 Mid-morning Preen", "13:00 Lunchtime Paddle", "17:30 Golden Hour Glow");

    public List<Treatment> getTreatments() { return treatments; }
    public List<Stylist> getStylists() { return stylists; }
    public List<String> getSpecies() { return species; }
    public List<String> getSlots() { return slots; }

    public Optional<Treatment> treatment(String slug) {
        return treatments.stream().filter(t -> t.getSlug().equals(slug)).findFirst();
    }

    public Optional<Stylist> stylist(String slug) {
        return stylists.stream().filter(s -> s.getSlug().equals(slug)).findFirst();
    }

    /** The treatment of the day changes daily, so every engine shows the same one. */
    public Treatment special() {
        return treatments.get(java.time.LocalDate.now().getDayOfYear() % treatments.size());
    }
}
