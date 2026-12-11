package dev.apotheotic_additions_compat.mixin;

import dev.shadowsoffire.apotheosis.adventure.affix.AttributeAffix;
import dev.shadowsoffire.apotheosis.adventure.loot.LootCategory;
import dev.shadowsoffire.apotheosis.adventure.loot.LootRarity;
import dev.shadowsoffire.placebo.util.StepFunction;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;
import java.util.Set;

@Mixin(value = AttributeAffix.class, remap = false)
public interface AttributeAffixAccessor {

    @Accessor("attribute")
    Attribute getAttribute();

    @Accessor("operation")
    AttributeModifier.Operation getOperation();

    @Accessor("values")
    Map<LootRarity, StepFunction> getValues();

    @Mutable
    @Accessor("values")
    void setValues(Map<LootRarity, StepFunction> values);

    @Accessor("modifiers")
    Map<LootRarity, AttributeAffix.ModifierInst> getModifiers();

    @Mutable
    @Accessor("modifiers")
    void setModifiers(Map<LootRarity, AttributeAffix.ModifierInst> modifiers);

    @Accessor("types")
    Set<LootCategory> getTypes();
}
