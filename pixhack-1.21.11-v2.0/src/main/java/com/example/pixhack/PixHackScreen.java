package com.example.pixhack;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PixHackScreen extends Screen {
    private int panelTop;
    private int panelHeight;
    private int btnH;
    private int rowStep;
    private int titleY;
    private int sec0HeaderY;
    private int sec0BtnY;
    private int sec1HeaderY;
    private int sec1BtnY;
    private int sec2HeaderY;
    private int sec2BtnY;
    private int sec3HeaderY;
    private int sec3BtnY;
    private int footer1Y;
    private int footer2Y;

    public PixHackScreen() {
        super(Text.literal("PIX HACK v2.0"));
    }

    private void computeLayout() {
        boolean compact = this.height < 276;
        this.btnH = compact ? 13 : 16;
        int rowGap = 2;
        this.rowStep = btnH + rowGap;
        int secGap = compact ? 2 : 4;
        int headerToBtn = compact ? 9 : 10;

        int y = compact ? 3 : 5;
        this.titleY = y;
        y += compact ? 9 : 11;

        // Bereich 0: ULTRA PASS (1 Reihe: Full Self Fight & Auto-Lava)
        this.sec0HeaderY = y;
        y += headerToBtn;
        this.sec0BtnY = y;
        y += rowStep - rowGap + secGap;

        // Bereich 1: X-Ray, Radar & Freecam (2 Reihen)
        this.sec1HeaderY = y;
        y += headerToBtn;
        this.sec1BtnY = y;
        y += rowStep * 2 - rowGap + secGap;

        // Bereich 2: PvP & Smart KillAura (4 Reihen)
        this.sec2HeaderY = y;
        y += headerToBtn;
        this.sec2BtnY = y;
        y += rowStep * 4 - rowGap + secGap;

        // Bereich 3: Fliegen (2 Reihen)
        this.sec3HeaderY = y;
        y += headerToBtn;
        this.sec3BtnY = y;
        y += rowStep * 2 - rowGap + (compact ? 3 : 4);

        // Footer
        this.footer1Y = y;
        y += compact ? 9 : 10;
        this.footer2Y = y;
        y += compact ? 10 : 11;

        this.panelHeight = y;
        this.panelTop = Math.max(3, (this.height - this.panelHeight) / 2);
    }

    @Override
    protected void init() {
        computeLayout();

        int cx = this.width / 2;
        int w = 240;
        int half = 118;

        // 0. ULTRA PASS: FULL SELF FIGHTING & AUTO-LAVA
        int uTop = panelTop + sec0BtnY;
        this.addDrawableChild(ButtonWidget.builder(
            Text.literal(getSelfFightLabel()),
            btn -> {
                PixHackClient.toggleFullSelfFighting();
                btn.setMessage(Text.literal(getSelfFightLabel()));
            }
        ).dimensions(cx - w / 2, uTop, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal(getAutoLavaLabel()),
            btn -> {
                PixHackClient.toggleAutoLava();
                btn.setMessage(Text.literal(getAutoLavaLabel()));
            }
        ).dimensions(cx + 2, uTop, half, btnH).build());

        // 1. PREMIUM X-RAY, AUTO-LOESCHEN, RADAR & FREECAM
        int r1 = panelTop + sec1BtnY;
        this.addDrawableChild(ButtonWidget.builder(
            Text.literal(getVisualXrayLabel()),
            btn -> {
                PixHackClient.toggleVisualXray();
                btn.setMessage(Text.literal(getVisualXrayLabel()));
            }
        ).dimensions(cx - w / 2, r1, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal(getAutoExtinguishLabel()),
            btn -> {
                PixHackClient.toggleAutoExtinguish();
                btn.setMessage(Text.literal(getAutoExtinguishLabel()));
            }
        ).dimensions(cx + 2, r1, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal(getRadarLabel()),
            btn -> {
                PixHackClient.toggleRadar();
                btn.setMessage(Text.literal(getRadarLabel()));
            }
        ).dimensions(cx - w / 2, r1 + rowStep, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal(getFreecamLabel()),
            btn -> {
                PixHackClient.toggleFreecam();
                btn.setMessage(Text.literal(getFreecamLabel()));
            }
        ).dimensions(cx + 2, r1 + rowStep, half, btnH).build());

        // 2. PVP & SMART KILLAURA
        int kaTop = panelTop + sec2BtnY;
        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("KillAura: " + (PixHackClient.killAuraEnabled ? "§cAN" : "§7AUS")),
            btn -> {
                PixHackClient.killAuraEnabled = !PixHackClient.killAuraEnabled;
                btn.setMessage(Text.literal("KillAura: " + (PixHackClient.killAuraEnabled ? "§cAN" : "§7AUS")));
            }
        ).dimensions(cx - w / 2, kaTop, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Smart-Stealth: " + (PixHackClient.smartAntiCheatMode ? "§aAN" : "§7AUS")),
            btn -> {
                PixHackClient.smartAntiCheatMode = !PixHackClient.smartAntiCheatMode;
                btn.setMessage(Text.literal("Smart-Stealth: " + (PixHackClient.smartAntiCheatMode ? "§aAN" : "§7AUS")));
            }
        ).dimensions(cx + 2, kaTop, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("ShieldBreak: " + (PixHackClient.autoShieldBreak ? "§6AN" : "§7AUS")),
            btn -> {
                PixHackClient.autoShieldBreak = !PixHackClient.autoShieldBreak;
                btn.setMessage(Text.literal("ShieldBreak: " + (PixHackClient.autoShieldBreak ? "§6AN" : "§7AUS")));
            }
        ).dimensions(cx - w / 2, kaTop + rowStep, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Crit: §e" + PixHackClient.getCritModeLabel()),
            btn -> {
                PixHackClient.critMode = (PixHackClient.critMode + 1) % 3;
                btn.setMessage(Text.literal("Crit: §e" + PixHackClient.getCritModeLabel()));
            }
        ).dimensions(cx + 2, kaTop + rowStep, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Reichweite: §a" + PixHackClient.KILLAURA_RANGES[PixHackClient.killAuraRangeIndex] + "m"),
            btn -> {
                PixHackClient.killAuraRangeIndex = (PixHackClient.killAuraRangeIndex + 1) % PixHackClient.KILLAURA_RANGES.length;
                btn.setMessage(Text.literal("Reichweite: §a" + PixHackClient.KILLAURA_RANGES[PixHackClient.killAuraRangeIndex] + "m"));
            }
        ).dimensions(cx - w / 2, kaTop + rowStep * 2, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Ziel: §b" + PixHackClient.getTargetModeLabel()),
            btn -> {
                PixHackClient.killAuraTargetMode = (PixHackClient.killAuraTargetMode + 1) % 3;
                btn.setMessage(Text.literal("Ziel: §b" + PixHackClient.getTargetModeLabel()));
            }
        ).dimensions(cx + 2, kaTop + rowStep * 2, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Auto-Sprint: " + (PixHackClient.autoSprintEnabled ? "§aAN" : "§7AUS")),
            btn -> {
                PixHackClient.autoSprintEnabled = !PixHackClient.autoSprintEnabled;
                btn.setMessage(Text.literal("Auto-Sprint: " + (PixHackClient.autoSprintEnabled ? "§aAN" : "§7AUS")));
            }
        ).dimensions(cx - w / 2, kaTop + rowStep * 3, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Auto-Heal: " + (PixHackClient.autoHealEnabled ? "§dAN" : "§7AUS")),
            btn -> {
                PixHackClient.toggleAutoHeal();
                btn.setMessage(Text.literal("Auto-Heal: " + (PixHackClient.autoHealEnabled ? "§dAN" : "§7AUS")));
            }
        ).dimensions(cx + 2, kaTop + rowStep * 3, half, btnH).build());

        // 3. FLIEGEN
        int flyTop = panelTop + sec3BtnY;
        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Fliegen: " + (PixHackClient.flyEnabled ? "§aAN" : "§7AUS")),
            btn -> {
                PixHackClient.flyEnabled = !PixHackClient.flyEnabled;
                btn.setMessage(Text.literal("Fliegen: " + (PixHackClient.flyEnabled ? "§aAN" : "§7AUS")));
            }
        ).dimensions(cx - w / 2, flyTop, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Modus: §b" + PixHackClient.getFlyModeLabel()),
            btn -> {
                PixHackClient.cycleFlyMode();
                btn.setMessage(Text.literal("Modus: §b" + PixHackClient.getFlyModeLabel()));
            }
        ).dimensions(cx + 2, flyTop, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Tempo: §e" + PixHackClient.getFlySpeedLabel()),
            btn -> {
                PixHackClient.flySpeedIndex = (PixHackClient.flySpeedIndex + 1) % 3;
                btn.setMessage(Text.literal("Tempo: §e" + PixHackClient.getFlySpeedLabel()));
            }
        ).dimensions(cx - w / 2, flyTop + rowStep, half, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("NoFall: " + (PixHackClient.flyNoFall ? "§aAN" : "§7AUS")),
            btn -> {
                PixHackClient.flyNoFall = !PixHackClient.flyNoFall;
                btn.setMessage(Text.literal("NoFall: " + (PixHackClient.flyNoFall ? "§aAN" : "§7AUS")));
            }
        ).dimensions(cx + 2, flyTop + rowStep, half, btnH).build());
    }

    private static String getSelfFightLabel() {
        String keyStr = PixHackClient.toggleSelfFightKey != null
            ? PixHackClient.toggleSelfFightKey.getBoundKeyLocalizedText().getString()
            : "R";
        if (!PixHackClient.hasUltraAccessNow()) {
            return "§b[ULTRA] §7Self-Fight";
        }
        return "Self-Fight [" + keyStr + "]: " + (PixHackClient.fullSelfFightingEnabled ? "§bAN" : "§7AUS");
    }

    private static String getAutoLavaLabel() {
        if (!PixHackClient.hasUltraAccessNow()) {
            return "§b[ULTRA] §7Auto-Lava";
        }
        return "Auto-Lava: " + (PixHackClient.autoLavaEnabled ? "§6AN" : "§7AUS");
    }

    private static String getVisualXrayLabel() {
        if (!PixHackClient.isPremiumUnlocked) {
            return "§6[PREM] §7X-Ray [X]";
        }
        return "X-Ray [X]: " + (PixHackClient.visualXrayEnabled ? "§bAN" : "§7AUS");
    }

    private static String getRadarLabel() {
        if (!PixHackClient.isPremiumUnlocked) {
            return "§6[PREMIUM] §7Radar";
        }
        return "Radar (48m): " + (PixHackClient.radarEnabled ? "§dAN" : "§7AUS");
    }

    private static String getFreecamLabel() {
        if (!PixHackClient.isPremiumUnlocked) {
            return "§6[PREMIUM] §7Freecam";
        }
        return "Freecam: " + (PixHackClient.freecamEnabled ? "§eAN" : "§7AUS");
    }

    private static String getAutoExtinguishLabel() {
        if (!PixHackClient.isPremiumUnlocked) {
            return "§6[PREMIUM] §7Loeschen";
        }
        return "Auto-Loeschen: " + (PixHackClient.autoExtinguishEnabled ? "§9AN" : "§7AUS");
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x88000000);
        int cx = this.width / 2;
        int borderColor = PixHackClient.isOwnerUnlocked
            ? 0xFFFF3355
            : (PixHackClient.isUltraUnlocked ? 0xFF22D3EE : (PixHackClient.isPremiumUnlocked ? 0xFFFFAA00 : 0xFFB84DFF));

        context.fill(cx - 134, panelTop, cx + 134, panelTop + panelHeight, 0xDD12081F);
        context.drawStrokedRectangle(cx - 134, panelTop, 268, panelHeight, borderColor);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        int cx = this.width / 2;

        String status = PixHackClient.isOwnerUnlocked
            ? "§4§lOWNER"
            : (PixHackClient.isUltraUnlocked ? "§b§lULTRA" : (PixHackClient.isPremiumUnlocked ? "§6PREMIUM" : "§7FREE"));
        context.drawCenteredTextWithShadow(this.textRenderer, "§5§lPIX §d§lHACK §7v2.0 [" + status + "§7]", cx, panelTop + titleY, 0xFFFFFFFF);
        String ultraHeader = (!PixHackClient.isUltraUnlocked && PixHackClient.isPremiumUnlocked)
            ? "§b--- Ultra Pass (Test heute: " + PixHackClient.getRemainingTrialFormatted() + ") ---"
            : "§b--- Ultra Pass: Self-Fight & Auto-Lava ---";
        context.drawCenteredTextWithShadow(this.textRenderer, ultraHeader, cx, panelTop + sec0HeaderY, 0xFF22D3EE);
        context.drawCenteredTextWithShadow(this.textRenderer, "§6--- Premium X-Ray, Radar & Freecam ---", cx, panelTop + sec1HeaderY, 0xFFFFAA00);
        context.drawCenteredTextWithShadow(this.textRenderer, "§c--- PvP, KillAura & Auto-Heal ---", cx, panelTop + sec2HeaderY, 0xFFFF5555);
        context.drawCenteredTextWithShadow(this.textRenderer, "§a--- Fliegen (Ultra-Stealth = Premium) ---", cx, panelTop + sec3HeaderY, 0xFF55FF55);

        context.drawCenteredTextWithShadow(this.textRenderer, "§dBefehle: §e/games §7| §e/pix §7| §e/status §7| §e/play", cx, panelTop + footer1Y, 0xFFDDDDDD);
        if (PixHackClient.isOwnerUnlocked) {
            context.drawCenteredTextWithShadow(this.textRenderer, "§4§lOWNER §7(/deaktivieren | /aktivieren)", cx, panelTop + footer2Y, 0xFFFF5555);
        } else if (PixHackClient.isUltraUnlocked) {
            context.drawCenteredTextWithShadow(this.textRenderer, "§b§lULTRA PASS aktiv! §7(Unbegrenzt)", cx, panelTop + footer2Y, 0xFF22D3EE);
        } else if (PixHackClient.isPremiumUnlocked) {
            context.drawCenteredTextWithShadow(this.textRenderer, "§6Premium aktiv! §7(Ultra-Test: §b" + PixHackClient.getRemainingTrialFormatted() + "§7)", cx, panelTop + footer2Y, 0xFFFFAA00);
        } else {
            context.drawCenteredTextWithShadow(this.textRenderer, "§7Upgrade: §e/code <CODE>", cx, panelTop + footer2Y, 0xFFAAAAAA);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
