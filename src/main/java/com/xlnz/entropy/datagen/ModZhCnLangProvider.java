package com.xlnz.entropy.datagen;

import com.xlnz.entropy.Entropy;
import com.xlnz.entropy.block.ModBlocks;
import com.xlnz.entropy.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModZhCnLangProvider extends LanguageProvider {
    public ModZhCnLangProvider(PackOutput output) {
        super(output, Entropy.MOD_ID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        
        add(ModItems.STORAGE_CAPACITY_UPGRADE_1.get(), "初级数量升级");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_2.get(), "中级数量升级");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_3.get(), "高级数量升级");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_4.get(), "超级数量升级");
        add(ModItems.STORAGE_CAPACITY_UPGRADE_5.get(), "终极数量升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_1.get(), "初级槽位升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_2.get(), "中级槽位升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_3.get(), "高级槽位升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_4.get(), "超级槽位升级");
        add(ModItems.STORAGE_SLOT_UPGRADE_5.get(), "终极槽位升级");
        add(ModItems.ENTROPY.get(),  "熵");
        add(ModItems.HALO.get(), "熵环");
        add(ModBlocks.ENTROPY_BLOCK.get(), "熵立方");
        add(ModBlocks.ENTROPY_GENERATOR.get(), "熵发生器");
        add(ModBlocks.ENTROPY_STORAGE.get(), "熵存储器");
        add("itemGroup.entropy_tab", "熵");
        add("key.categories.entropy", "熵");
        add("key.entropy.annihilate", "熵灭");
        add("message.entropy.halo.cooldown", "熵灭冷却中，还有 %s 秒");
        add("tooltip.entropy.halo.active", "已激活");
        add("tooltip.entropy.halo.noactive", "尚未激活 —— 手持右键唤醒");
        add("tooltip.entropy.halo.notice", "激活后无法关闭");
        add("tooltip.entropy.halo.msg1", "跨越那万千岁月，直至最后的终点");
        add("tooltip.entropy.halo.msg2", "当你跨越了热寂，便知晓永恒的一瞬");
        add("tooltip.entropy.halo.msg3", "按下Shift键以展开权能");
        add("tooltip.entropy.halo.line1", "效果:");
        add("tooltip.entropy.halo.line2", "你将永远不朽");
        add("tooltip.entropy.halo.line3", "你将傲视世间");
        add("tooltip.entropy.halo.line4", "你将成为终极");
        add("tooltip.entropy.halo.line5", "死亡不再是你的限制，每一次复活后你将有60秒的无敌");
        add("tooltip.entropy.halo.line6", "环境伤害不再作用于你，弹射物减伤90%，虚空减伤90%");
        add("tooltip.entropy.halo.line7", "任何事物都不能对你造成致命伤害");
        add("tooltip.entropy.halo.line8", "世间再也不能对你造成负面效果，也不能使你饥饿，甚至不能动你半分");
        add("tooltip.entropy.halo.line9", "强化将成为永恒，你当有创造飞行之力");
        add("tooltip.entropy.halo.line10", "你的裁决将无视一切阻挡，熵灭之下，自身半径十六格范围内的敌人全部消失，冷却60秒");
        add("tooltip.entropy.halo.line11", "徒手将世界上的任何方块以原本的样子摘取");
        add("tooltip.entropy.halo.line12", "极端的科技，极端的数值");
        add("tooltip.entropy.halo.line13", "然而却只是它运转时的副产物");
        add("tooltip.entropy.items1", "熵值: %s");
        add("tooltip.entropy.items2", "数量: %s");
        add("container.entropy.storage", "熵存储器");
    }
}
