package com.praya.agarthalib.packet.item;

import com.praya.agarthalib.AgarthaLib;
import com.praya.agarthalib.handler.HandlerPacket;
import com.praya.agarthalib.utility.MathUtil;
import core.praya.agarthalib.builder.bridge.TagsNBTBooks;
import core.praya.agarthalib.builder.bridge.TagsNBTCustom;
import core.praya.agarthalib.builder.bridge.TagsNBTItem;
import core.praya.agarthalib.enums.main.Slot;
import core.praya.agarthalib.enums.main.TagsAttribute;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.bukkit.craftbukkit.v1_21_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class PacketItem_1_21_R3 extends HandlerPacket implements TagsNBTItem, TagsNBTBooks, TagsNBTCustom {

    public PacketItem_1_21_R3(final AgarthaLib plugin) {
        super(plugin);
    }

    private CompoundTag getCustomData(net.minecraft.world.item.ItemStack nmsItem) {
        CustomData customData = nmsItem.get(DataComponents.CUSTOM_DATA);
        return (customData != null) ? customData.copyTag() : new CompoundTag();
    }

    private void applyCustomData(net.minecraft.world.item.ItemStack nmsItem, CompoundTag tag, ItemStack bukkitItem) {
        if (tag == null || tag.isEmpty()) {
            nmsItem.remove(DataComponents.CUSTOM_DATA);
        } else {
            nmsItem.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        }
        bukkitItem.setItemMeta(CraftItemStack.asBukkitCopy(nmsItem).getItemMeta());
    }

    @Override
    public final void setString(String key, String parent, ItemStack item, String value) {
        final net.minecraft.world.item.ItemStack nmsItem = CraftItemStack.asNMSCopy(item);
        CompoundTag compound = getCustomData(nmsItem);
        if (parent != null) {
            CompoundTag sub = compound.getCompound(parent);
            sub.putString(key, value);
            compound.put(parent, sub);
        } else {
            compound.putString(key, value);
        }
        applyCustomData(nmsItem, compound, item);
    }

    @Override
    public final String getString(String key, String parent, ItemStack item) {
        final net.minecraft.world.item.ItemStack nmsItem = CraftItemStack.asNMSCopy(item);
        CompoundTag compound = getCustomData(nmsItem);
        if (parent != null) {
            return compound.contains(parent) ? compound.getCompound(parent).getString(key) : null;
        }
        return compound.getString(key);
    }

    @Override
    public final void setInt(String key, String parent, ItemStack item, int value) {
        final net.minecraft.world.item.ItemStack nmsItem = CraftItemStack.asNMSCopy(item);
        CompoundTag compound = getCustomData(nmsItem);
        if (parent != null) {
            CompoundTag sub = compound.getCompound(parent);
            sub.putInt(key, value);
            compound.put(parent, sub);
        } else {
            compound.putInt(key, value);
        }
        applyCustomData(nmsItem, compound, item);
    }

    @Override
    public final void remove(String key, String parent, ItemStack item) {
        final net.minecraft.world.item.ItemStack nmsItem = CraftItemStack.asNMSCopy(item);
        CompoundTag compound = getCustomData(nmsItem);
        if (parent != null) {
            if (compound.contains(parent)) compound.getCompound(parent).remove(key);
        } else {
            compound.remove(key);
        }
        applyCustomData(nmsItem, compound, item);
    }

    @Override
    public final void clearNBT(ItemStack item) {
        final net.minecraft.world.item.ItemStack nmsItem = CraftItemStack.asNMSCopy(item);
        nmsItem.set(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        item.setItemMeta(CraftItemStack.asBukkitCopy(nmsItem).getItemMeta());
    }

    @Override
    public final void addNBT(ItemStack item, TagsAttribute tags, double value, Slot slot) {
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            double finalValue = MathUtil.limitDouble(value, tags.getMinValue(), tags.getMaxValue());
            item.setItemMeta(meta);
        }
    }

    @Override
    public final void setUnbreakable(ItemStack item, boolean unbreakable) {
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setUnbreakable(unbreakable);
            item.setItemMeta(meta);
        }
    }

    @Override
    public final boolean isUnbreakable(ItemStack item) {
        return item.hasItemMeta() && item.getItemMeta().isUnbreakable();
    }

    @Override
    public final ItemStack createBook(String name, int amount, String title, String author, String... pages) {
        return null;
    }

    @Override
    public final void openBook(ItemStack book, Player player) {
        player.openBook(book);
    }

    @Override public void setDouble(String k, String p, ItemStack i, double v) {  }
    @Override public void setLong(String k, String p, ItemStack i, long v) {  }
    @Override public void setBoolean(String k, String p, ItemStack i, boolean v) {  }
    @Override public void setListString(String k, String p, ItemStack i, List<String> l) { }
    @Override public int getInt(String k, String p, ItemStack i) { return 0; }
    @Override public double getDouble(String k, String p, ItemStack i) { return 0.0; }
    @Override public long getLong(String k, String p, ItemStack i) { return 0L; }
    @Override public boolean getBoolean(String k, String p, ItemStack i) { return false; }
    @Override public List<String> getListString(String k, String p, ItemStack i) { return new ArrayList<>(); }
}