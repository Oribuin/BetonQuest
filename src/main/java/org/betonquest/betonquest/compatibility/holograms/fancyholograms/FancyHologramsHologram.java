package org.betonquest.betonquest.compatibility.holograms.fancyholograms;

import de.oliver.fancyholograms.api.data.ItemHologramData;
import de.oliver.fancyholograms.api.data.TextHologramData;
import de.oliver.fancyholograms.api.hologram.Hologram;
import org.betonquest.betonquest.compatibility.holograms.BetonHologram;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * DecentHolograms specific implementation of BetonHologram.
 */
@SuppressWarnings("PMD.TooManyMethods")
public class FancyHologramsHologram implements BetonHologram {
    /**
     * The hologram object from DecentHolograms.
     */
    private final Hologram hologram;

    /**
     * Indicates whether the hologram is disabled or not.
     */
    private boolean disabled;

    /**
     * Create a BetonHologram to wrap the given DecentHolograms hologram.
     *
     * @param hologram The hologram object to wrap
     */
    public FancyHologramsHologram(final Hologram hologram) {
        this.hologram = hologram;
    }

    @Override
    public void appendLine(final ItemStack item) {
        if (hologram.getData() instanceof final ItemHologramData data) {
            data.setItemStack(item);
        }
    }

    @Override
    public void appendLine(final String text) {
        if (hologram.getData() instanceof final TextHologramData data) {
            data.addLine(text);
        }
    }

    @Override
    public void setLine(final int index, final ItemStack item) {
        if (hologram.getData() instanceof final ItemHologramData data) {
            data.setItemStack(item);
        }
    }

    @Override
    public void setLine(final int index, final String text) {
        if (hologram.getData() instanceof final TextHologramData data) {
            final List<String> content = data.getText();
            content.set(index, text);
            data.setText(content);
        }
    }

    @Override
    public void createLines(final int startingIndex, final int linesAdded) {
        if (!(hologram.getData() instanceof final TextHologramData data)) return;

        for (int i = startingIndex; i < linesAdded; i++) {
            data.addLine("");
        }
    }

    @Override
    public void removeLine(final int index) {
        if (hologram.getData() instanceof final TextHologramData data) {
            data.removeLine(index);
        }
    }

    @Override
    public void show(final Player player) {
        hologram.showHologram(player);
    }

    @Override
    public void hide(final Player player) {
        hologram.hideHologram(player);
    }

    @Override
    public void move(final Location location) {
        hologram.getData().setLocation(location);
    }

    @Override
    public void showAll() {
        final List<Player> players = hologram.getData().getLocation().getWorld().getPlayers();
        hologram.showHologram(players);
        disabled = false;
    }

    @Override
    public void hideAll() {
        final List<Player> players = hologram.getData().getLocation().getWorld().getPlayers();
        hologram.hideHologram(players);
        disabled = true;
    }

    @Override
    public void delete() {
        hologram.deleteHologram();
    }

    @Override
    public boolean isDisabled() {
        return disabled;
    }

    @Override
    public void disable() {
        hideAll();
    }

    @Override
    public void enable() {
        showAll();
    }

    @Override
    public int size() {
        return hologram.getData() instanceof final TextHologramData data ? data.getText().size() : 0;
    }

    @Override
    public void clear() {
        if (hologram.getData() instanceof TextHologramData data) {
            data.setText(new ArrayList<>());
        }
    }

    @Override
    public Location getLocation() {
        return hologram.getData().getLocation();
    }
}
