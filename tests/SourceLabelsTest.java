package local.zhcommandhints;

public final class SourceLabelsTest {
    private static void check(boolean passed, String name) {
        if (!passed) throw new AssertionError(name);
    }

    private static void label(String actual, String expected) {
        check(expected.equals(actual), "label expected " + expected + ", got " + actual);
    }

    private static void root(String root, String expected) {
        check(expected.equals(CommandSources.source(root).label()), "source: " + root);
    }

    public static void main(String[] args) {
        for (String root : new String[]{"compute", "damage", "posteffect", "stopwatch", "swing"}) {
            root(root, "原版");
        }
        root("c2me", "C2ME");
        root("crash_assistant", "Crash Assistant");
        root("diorama-web", "Diorama");
        root("magiclib", "MagicLib");
        root("voicechat", "Simple Voice Chat");
        root("statistics", "Better Statistics Screen");
        root("stats", "Better Statistics Screen");
        root("display", "Dream Displays");
        root("fctp", "TweakerMore");
        root("stp", "TweakerMore");
        root("isorender", "Isometric Renders");
        root("voxy", "Voxy");
        root("noendflash", "No End Flash");
        root("ok_zoomer", "Ok Zoomer");
        root("skyboxify", "Skyboxify");
        root("ip", "LAN World Plug-n-Play");
        root("onlinemode", "LAN World Plug-n-Play");
        root("upnp", "LAN World Plug-n-Play");
        root("uuidfixer", "LAN World Plug-n-Play");
        root("config", "Forge Config API Port");
        root("fc", "Tweakeroo");
        root("pm", "Litematica");

        label(CommandProfile.get("@/c2me", null), "C2ME 区块引擎");
        label(CommandProfile.get("compute/default", null), "默认位置计算");
        label(CommandProfile.get("diorama-web/marker/add", null), "添加地图标记");
        label(CommandProfile.get("magiclib/list/default", null), "列出默认 MagicLib 规则");
        label(CommandProfile.get("isorender/unsafe/enable", null), "启用不安全模式");
        label(CommandProfile.get("voxy/import/current", null), "导入当前世界");
        label(CommandProfile.get("uuidfixer/default-online", null), "设置默认正版验证策略");
        label(CommandProfile.get("@/display", null), "Dream Displays 显示器");
        label(CommandProfile.get("@/fc", null), "FreeCam 预设");
        label(CommandProfile.get("fc/add", null), "添加预设");
        label(CommandProfile.get("fc/del_all", null), "删除全部预设");
        label(CommandProfile.get("@/pm", null), "放置管理器");
        label(CommandProfile.get("pm/ci", null), "区块加载调试");
        label(CommandProfile.get("pm/rb", null), "重建区块");
        label(CommandProfile.get("@/gamemode", null), "切换游戏模式");
        label(CommandProfile.get("@/gamerule", null), "游戏规则");
        label(CommandProfile.get("gamerule/limited_crafting", null), "限制合成");
        label(CommandProfile.get("gamerule/spawn_monsters", null), "生成怪物");
        label(CommandProfile.get("gamerule/spawn_mobs", null), "生成生物");
        System.out.println("SourceLabelsTest passed");
    }
}
