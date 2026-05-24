package com.renewedtools.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.PageButton;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import com.renewedtools.client.font.GuidebookTitleTexture;

import java.util.ArrayList;
import java.util.List;

public class RenewedToolsGuideScreen extends Screen {
    private static final ResourceLocation BOOK_GUI =
            ResourceLocation.fromNamespaceAndPath("renewed_tools", "textures/gui/book_gui.png");

    private static final ResourceLocation BOOK_COVER =
            ResourceLocation.fromNamespaceAndPath("renewed_tools", "textures/gui/book_cover.png");

    // book_gui.png 全体サイズ
    private static final int BOOK_TEXTURE_WIDTH = 512;
    private static final int BOOK_TEXTURE_HEIGHT = 512;

    // book_cover.png 全体サイズ
    private static final int COVER_TEXTURE_WIDTH = 512;
    private static final int COVER_TEXTURE_HEIGHT = 512;

    // 見開きGUI表示サイズ
    private static final int GUI_WIDTH = 410;
    private static final int GUI_HEIGHT = 205;

    // 上の本フレーム部分（book_gui.png）
    private static final int FRAME_U = 0;
    private static final int FRAME_V = 0;
    private static final int FRAME_WIDTH = 410;
    private static final int FRAME_HEIGHT = 200;

    // 下の紙ページ部分（book_gui.png）
    private static final int PAPER_U = 7;
    private static final int PAPER_V = 205;
    private static final int PAPER_WIDTH = 400;
    private static final int PAPER_HEIGHT = 187;

    // 紙を上フレームへ重ねる位置
    private static final int PAPER_DRAW_X = 6;
    private static final int PAPER_DRAW_Y = 7;

    // 表紙に使う赤い本部分（book_cover.png の左上）
    private static final int COVER_U = 0;
    private static final int COVER_V = 0;
    private static final int COVER_WIDTH = 205;
    private static final int COVER_HEIGHT = 205;

    // 金色イラスト（上の小さい装飾）
    private static final int COVER_ORNAMENT_TOP_U = 82;
    private static final int COVER_ORNAMENT_TOP_V = 208;
    private static final int COVER_ORNAMENT_TOP_WIDTH = 44;
    private static final int COVER_ORNAMENT_TOP_HEIGHT = 54;

    // 金色イラスト（下の大きい装飾）
    private static final int COVER_ORNAMENT_BOTTOM_U = 31;
    private static final int COVER_ORNAMENT_BOTTOM_V = 299;
    private static final int COVER_ORNAMENT_BOTTOM_WIDTH = 146;
    private static final int COVER_ORNAMENT_BOTTOM_HEIGHT = 63;

    // 本文の文字位置
    private static final int LEFT_TEXT_X = 42;
    private static final int RIGHT_TEXT_X = 218;
    private static final int TEXT_Y = 37;
    private static final int PAGE_TEXT_WIDTH = 135;
    private static final int PAGE_TEXT_HEIGHT = 110;

    private static final int TEXT_COLOR = 0xFF000000;
    private static final int COVER_TEXT_COLOR = 0xFFF5E7B8;

    private static final float TITLE_SCALE = 1.15F;

    private boolean showingCover = true;
    private int currentSpread = 0;


    private PageButton coverForwardButton;
    private PageButton forwardButton;
    private PageButton backButton;
    private Button backToTocButton;

    private final List<Button> tocButtons = new ArrayList<>();

    private record GuidePage(String title, String body) {}

    private record GuideSpread(String tocLabel, GuidePage left, GuidePage right) {}

    private final List<GuideSpread> spreads = List.of(
            new GuideSpread(
                    "目次",
                    new GuidePage(
                            "ガイドブック",
                            """
                            この本では、
                            RenewedToolsで追加される鉱石や素材について紹介します。
                            
            
                            右のページの項目を選ぶと、
                            対応するページへ移動できます。
                            """
                    ),
                    new GuidePage(
                            "目次",
                            ""
                    )
            ),

            new GuideSpread(
                    "ラスティア",
                    new GuidePage(
                            "ラスティア",
                            """
                            通常世界の地下で見つかる赤茶色の鉱石です。

                            鉄より少し強い素材で、序盤から中盤の道具や防具に向いています。
                            """
                    ),
                    new GuidePage(
                            "入手と使い道",
                            """
                            ラスティア鉱石を精錬すると、ラスティアインゴットを入手できます。

                            ラスティアの剣、ツルハシ、斧、シャベル、クワ、防具の素材になります。
                            """
                    )
            ),

            new GuideSpread(
                    "クロムスチール",
                    new GuidePage(
                            "クロムスチール",
                            """
                            通常世界の深い場所で見つかる硬い金属鉱石です。

                            ラスティアよりも強力な道具や防具の素材になります。
                            """
                    ),
                    new GuidePage(
                            "入手と使い道",
                            """
                            クロムスチール鉱石を精錬すると、クロムスチールインゴットを入手できます。

                            中盤以降の道具や防具の素材として使えます。
                            """
                    )
            ),

            new GuideSpread(
                    "ルミナイト",
                    new GuidePage(
                            "ルミナイト",
                            """
                            通常世界の深い場所でまれに見つかる、淡く輝く鉱石です。

                            ダイヤモンドより少し強い素材として使えます。
                            """
                    ),
                    new GuidePage(
                            "入手と使い道",
                            """
                            ルミナイト鉱石を精錬すると、ルミナイトインゴットを入手できます。

                            高性能な道具や防具の素材になります。
                            """
                    )
            ),

            new GuideSpread(
                    "ガルナイト",
                    new GuidePage(
                            "ガルナイト",
                            """
                            ネザーで見つかる鉱石です。

                            高温の環境で形成された結晶で、通常世界では見つかりません。
                            """
                    ),
                    new GuidePage(
                            "入手と使い道",
                            """
                            ガルナイト鉱石から、ガルナイトのかけらを入手できます。

                            ガルナイト装備は、ネザー由来の力を持つ上位素材として使えます。
                            """
                    )
            ),

            new GuideSpread(
                    "エンダイト",
                    new GuidePage(
                            "エンダイト",
                            """
                            エンドで見つかる希少な鉱石です。

                            エンドの島々に生成される、非常に強力な素材です。
                            """
                    ),
                    new GuidePage(
                            "入手と使い道",
                            """
                            エンダイト鉱石のほか、エンドストーンを壊したときに低確率でエンダイトクリスタルが見つかることがあります。

                            エンダイト装備は最上位寄りの性能を目指しています。
                            """
                    )
            ),

            new GuideSpread(
                    "ゼニス",
                    new GuidePage(
                            "ゼニス",
                            """
                            ゼニスは、今後の上位素材として調整中の特別な素材です。

                            ゼニス鉱石やゼニスジェムを中心に、使い道を追加していきます。
                            """
                    ),
                    new GuidePage(
                            "予定",
                            """
                            ルミナイト、ガルナイト、エンダイトと関係する素材として実装予定です。

                            Alpha版では、まず最低限の使い道を用意します。
                            """
                    )
            ),

            new GuideSpread(
                    "Alpha版",
                    new GuidePage(
                            "Alpha版について",
                            """
                            Renewed Toolsは現在開発中のalpha版です。

                            鉱石生成、レシピ、テクスチャ、性能バランスは今後調整される可能性があります。
                            """
                    ),
                    new GuidePage(
                            "今後の予定",
                            """
                            ・テクスチャの調整
                            ・ガイドブックの改良
                            ・ゼニスの用途実装
                            ・全体バランス調整
                            """
                    )
            )
    );

    public RenewedToolsGuideScreen() {
        super(Component.literal("Renewed Tools Guide"));
    }

    @Override
    protected void init() {
        int guiX = (this.width - GUI_WIDTH) / 2;
        int guiY = 8;

        this.addRenderableWidget(
                Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
                        .bounds(this.width / 2 - 100, guiY + GUI_HEIGHT + 18, 200, 20)
                        .build()
        );

        // 表紙専用の「開く」ボタン。
        // 表紙中央寄りに置くため、本文用より左にしています。
        this.coverForwardButton = this.addRenderableWidget(
                new PageButton(guiX + 273, guiY + 172, true, button -> this.openGuideFromCover(), true)
        );

        // 本文ページ用の戻るボタン。
        this.backButton = this.addRenderableWidget(
                new PageButton(guiX + 28, guiY + 172, false, button -> this.pageBack(), true)
        );

        // 本文ページ用の次へボタン。
        this.forwardButton = this.addRenderableWidget(
                new PageButton(guiX + 362, guiY + 172, true, button -> this.pageForward(), true)
        );


        this.updateButtonVisibility();

        // 各説明ページから目次へ戻る小さめボタン
        // currentSpread > 0 のときだけ表示する
        this.backToTocButton = this.addRenderableWidget(
                Button.builder(Component.literal("目次へ"), button -> this.jumpToSpread(0))
                        .bounds(guiX + 310, guiY + 14, 46, 14)
                        .build()
        );
    }

    private void createTocButtons(int guiX, int guiY) {
        this.tocButtons.clear();

        int buttonX = guiX + 232;
        int startY = guiY + 56;
        int buttonWidth = 132;
        int buttonHeight = 14;
        int gapY = 15;

        Button rustia = this.addRenderableWidget(
                Button.builder(Component.literal("ラスティア"), b -> this.jumpToSpread(1))
                        .bounds(buttonX, startY, buttonWidth, buttonHeight)
                        .build()
        );
        Button chromesteel = this.addRenderableWidget(
                Button.builder(Component.literal("クロムスチール"), b -> this.jumpToSpread(2))
                        .bounds(buttonX, startY + gapY, buttonWidth, buttonHeight)
                        .build()
        );
        Button luminite = this.addRenderableWidget(
                Button.builder(Component.literal("ルミナイト"), b -> this.jumpToSpread(3))
                        .bounds(buttonX, startY + gapY * 2, buttonWidth, buttonHeight)
                        .build()
        );
        Button garnite = this.addRenderableWidget(
                Button.builder(Component.literal("ガルナイト"), b -> this.jumpToSpread(4))
                        .bounds(buttonX, startY + gapY * 3, buttonWidth, buttonHeight)
                        .build()
        );
        Button endhite = this.addRenderableWidget(
                Button.builder(Component.literal("エンダイト"), b -> this.jumpToSpread(5))
                        .bounds(buttonX, startY + gapY * 4, buttonWidth, buttonHeight)
                        .build()
        );
        Button zenith = this.addRenderableWidget(
                Button.builder(Component.literal("ゼニス"), b -> this.jumpToSpread(6))
                        .bounds(buttonX, startY + gapY * 5, buttonWidth, buttonHeight)
                        .build()
        );
        Button alpha = this.addRenderableWidget(
                Button.builder(Component.literal("Alpha版"), b -> this.jumpToSpread(7))
                        .bounds(buttonX, startY + gapY * 6, buttonWidth, buttonHeight)
                        .build()
        );

        this.tocButtons.add(rustia);
        this.tocButtons.add(chromesteel);
        this.tocButtons.add(luminite);
        this.tocButtons.add(garnite);
        this.tocButtons.add(endhite);
        this.tocButtons.add(zenith);
        this.tocButtons.add(alpha);

        // 作成直後は一旦すべて非表示にする
        // updateButtonVisibility() が必要な場面だけ表示する
        for (Button button : this.tocButtons) {
            button.visible = false;
            button.active = false;
        }
    }

    //戻るボタン用メソッド
    private void pageBack() {
        if (this.showingCover) {
            return;
        }

        if (this.currentSpread > 0) {
            this.currentSpread--;
        } else {
            this.showingCover = true;
        }

        this.updateButtonVisibility();
    }

    //進むボタン用メソッド
    private void pageForward() {
        if (this.currentSpread < this.spreads.size() - 1) {
            this.currentSpread++;
        }

        this.updateButtonVisibility();
    }

    //表紙ボタン専用メソッド
    private void openGuideFromCover() {
        this.showingCover = false;
        this.currentSpread = 0;

        // 表紙ボタンを押した時だけ、目次ボタンを作る
        if (this.tocButtons.isEmpty()) {
            int guiX = (this.width - GUI_WIDTH) / 2;
            int guiY = 8;
            this.createTocButtons(guiX, guiY);
        }

        this.updateButtonVisibility();
    }

    //指定した見開きページへ移動するメソッド
    private void jumpToSpread(int spreadIndex) {
        if (spreadIndex < 0 || spreadIndex >= this.spreads.size()) {
            return;
        }

        this.showingCover = false;
        this.currentSpread = spreadIndex;
        this.updateButtonVisibility();
    }

    private void updateButtonVisibility() {

        // 表紙表示中は、目次ボタンを絶対に表示しない
        if (this.showingCover) {
            for (Button button : this.tocButtons) {
                button.visible = false;
                button.active = false;
            }
        }

        boolean showTocButtons = !this.showingCover && this.currentSpread == 0;

        if (this.coverForwardButton != null) {
            this.coverForwardButton.visible = this.showingCover;
            this.coverForwardButton.active = this.showingCover;
        }

        if (this.backButton != null) {
            this.backButton.visible = !this.showingCover;
            this.backButton.active = !this.showingCover;
        }

        if (this.forwardButton != null) {
            boolean showForward = !this.showingCover && this.currentSpread < this.spreads.size() - 1;
            this.forwardButton.visible = showForward;
            this.forwardButton.active = showForward;
        }

        if (this.backToTocButton != null) {
            boolean showBackToToc = !this.showingCover && this.currentSpread > 0;
            this.backToTocButton.visible = showBackToToc;
            this.backToTocButton.active = showBackToToc;
        }

        for (Button button : this.tocButtons) {
            button.visible = showTocButtons;
            button.active = showTocButtons;
        }
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.renderBackground(guiGraphics, mouseX, mouseY, partialTick);

        if (this.showingCover) {
            this.renderCover(guiGraphics);
        } else {
            this.renderSpreadBackground(guiGraphics);
        }
    }

    private void renderCover(GuiGraphics guiGraphics) {
        int guiX = (this.width - GUI_WIDTH) / 2;
        int guiY = 8;

        // 表紙全体の左上位置
        int coverX = guiX + (GUI_WIDTH - COVER_WIDTH) / 2;
        int coverY = guiY;

        // 表紙本体
        guiGraphics.blit(
                RenderPipelines.GUI_TEXTURED,
                BOOK_COVER,
                coverX,
                coverY,
                COVER_U,
                COVER_V,
                COVER_WIDTH,
                COVER_HEIGHT,
                COVER_TEXTURE_WIDTH,
                COVER_TEXTURE_HEIGHT
        );

        // 上の小さい金色イラスト
        int ornamentTopX = coverX + (COVER_WIDTH - COVER_ORNAMENT_TOP_WIDTH) / 2;
        int ornamentTopY = coverY + 58;
        guiGraphics.blit(
                RenderPipelines.GUI_TEXTURED,
                BOOK_COVER,
                ornamentTopX,
                ornamentTopY,
                COVER_ORNAMENT_TOP_U,
                COVER_ORNAMENT_TOP_V,
                COVER_ORNAMENT_TOP_WIDTH,
                COVER_ORNAMENT_TOP_HEIGHT,
                COVER_TEXTURE_WIDTH,
                COVER_TEXTURE_HEIGHT
        );

        // 下の大きい金色イラスト
        int ornamentBottomX = coverX + (COVER_WIDTH - COVER_ORNAMENT_BOTTOM_WIDTH) / 2;
        int ornamentBottomY = coverY + 102;
        guiGraphics.blit(
                RenderPipelines.GUI_TEXTURED,
                BOOK_COVER,
                ornamentBottomX,
                ornamentBottomY,
                COVER_ORNAMENT_BOTTOM_U,
                COVER_ORNAMENT_BOTTOM_V,
                COVER_ORNAMENT_BOTTOM_WIDTH,
                COVER_ORNAMENT_BOTTOM_HEIGHT,
                COVER_TEXTURE_WIDTH,
                COVER_TEXTURE_HEIGHT
        );

        // 表紙タイトル「GUIDEBOOK」の描画位置
        // 第3引数：X座標。this.width / 2 が画面中央。+3 で少し右へ移動
        // 第4引数：Y座標。coverY + 160 が表紙内での縦位置
        GuidebookTitleTexture.draw(guiGraphics, "GUIDEBOOK", this.width / 2+3, coverY + 33);

    }

    private void renderSpreadBackground(GuiGraphics guiGraphics) {
        int guiX = (this.width - GUI_WIDTH) / 2;
        int guiY = 8;

        guiGraphics.blit(
                RenderPipelines.GUI_TEXTURED,
                BOOK_GUI,
                guiX,
                guiY,
                FRAME_U,
                FRAME_V,
                FRAME_WIDTH,
                FRAME_HEIGHT,
                BOOK_TEXTURE_WIDTH,
                BOOK_TEXTURE_HEIGHT
        );

        guiGraphics.blit(
                RenderPipelines.GUI_TEXTURED,
                BOOK_GUI,
                guiX + PAPER_DRAW_X,
                guiY + PAPER_DRAW_Y,
                PAPER_U,
                PAPER_V,
                PAPER_WIDTH,
                PAPER_HEIGHT,
                BOOK_TEXTURE_WIDTH,
                BOOK_TEXTURE_HEIGHT
        );
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        // ボタンを描画する前に、必ず表示/非表示を更新する
        this.updateButtonVisibility();

        // ここでボタン類が描画される
        super.render(guiGraphics, mouseX, mouseY, partialTick);

        // 表紙表示中は本文ページを描画しない
        if (this.showingCover) {
            return;
        }

        int guiX = (this.width - GUI_WIDTH) / 2;
        int guiY = 8;

        GuideSpread spread = this.spreads.get(this.currentSpread);

        int leftPageNumber = this.currentSpread * 2 + 1;
        int rightPageNumber = this.currentSpread * 2 + 2;
        int totalPages = this.spreads.size() * 2;

        this.renderPage(
                guiGraphics,
                spread.left(),
                guiX + LEFT_TEXT_X,
                guiY + TEXT_Y,
                leftPageNumber,
                totalPages,
                true
        );

        this.renderPage(
                guiGraphics,
                spread.right(),
                guiX + RIGHT_TEXT_X,
                guiY + TEXT_Y,
                rightPageNumber,
                totalPages,
                false
        );
    }


    //ページ描画の設定
    private void renderPage(
            GuiGraphics guiGraphics,
            GuidePage page,
            int textX,
            int textY,
            int pageNumber,
            int totalPages,
            boolean leftPage
    ) {
        // 1. ページ見出しを描画
        this.drawPageTitle(guiGraphics, page.title(), textX, textY);

        // 2. 本文をページ幅に合わせて折り返す
        List<FormattedCharSequence> bodyLines =
                this.font.split(Component.literal(page.body()), PAGE_TEXT_WIDTH);

        // 3. 本文を描画
        int bodyStartY = textY + 22;
        int maxLines = PAGE_TEXT_HEIGHT / 9;

        for (int lineIndex = 0; lineIndex < Math.min(maxLines, bodyLines.size()); lineIndex++) {
            guiGraphics.drawString(
                    this.font,
                    bodyLines.get(lineIndex),
                    textX,
                    bodyStartY + lineIndex * 9,
                    TEXT_COLOR,
                    false
            );
        }

        // 4. ページ番号をページ下部の中央に描画
        this.drawPageNumber(guiGraphics, textX, textY, pageNumber, totalPages, leftPage);
    }

    private void drawPageTitle(GuiGraphics guiGraphics, String title, int x, int y) {
        // 見出し文字を描画
        guiGraphics.drawString(
                this.font,
                title,
                x,
                y,
                TEXT_COLOR,
                false
        );

        // 見出しの下線を描画
        int underlineWidth = Math.min(PAGE_TEXT_WIDTH, this.font.width(title) + 8);
        int underlineY = y + 12;

        guiGraphics.fill(
                x,
                underlineY,
                x + underlineWidth,
                underlineY + 1,
                TEXT_COLOR
        );
    }

    // ページ番号の縦位置
    // 数値を小さくすると上へ、大きくすると下へ移動する
    private static final int PAGE_NUMBER_Y_OFFSET = 132;
    private static final int PAGE_NUMBER_OUTSIDE_OFFSET = 17;

    //ページ数の追加
    private void drawPageNumber(
            GuiGraphics guiGraphics,
            int textX,
            int textY,
            int pageNumber,
            int totalPages,
            boolean leftPage
    ) {
        Component pageNumberText = Component.literal(pageNumber + " / " + totalPages);

        // ページ本文エリアの中央
        int pageNumberX = textX + (PAGE_TEXT_WIDTH - this.font.width(pageNumberText)) / 2;

        // 左ページなら左へ、右ページなら右へ7pxずらす
        if (leftPage) {
            pageNumberX -= PAGE_NUMBER_OUTSIDE_OFFSET;
        } else {
            pageNumberX += PAGE_NUMBER_OUTSIDE_OFFSET;
        }

        int pageNumberY = textY + PAGE_NUMBER_Y_OFFSET;

        guiGraphics.drawString(
                this.font,
                pageNumberText,
                pageNumberX,
                pageNumberY,
                TEXT_COLOR,
                false
        );
    }

    private void drawCenteredScaledString(GuiGraphics guiGraphics, String text, int centerX, int y, float scale, int color) {
        int textWidth = this.font.width(text);
        int drawX = Math.round((centerX - (textWidth * scale) / 2.0F) / scale);
        int drawY = Math.round(y / scale);

        guiGraphics.pose().pushMatrix();
        guiGraphics.pose().scale(scale, scale);

        guiGraphics.drawString(
                this.font,
                text,
                drawX,
                drawY,
                color,
                false
        );

        guiGraphics.pose().popMatrix();
    }

    @Override
    public boolean isInGameUi() {
        return true;
    }
}