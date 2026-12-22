package com.example.ui.theme

import android.content.Context
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.intl.LocaleList
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import androidx.core.content.res.ResourcesCompat
import androidx.compose.material3.Text
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.ArabicFontOption
import com.example.data.model.UiFontStyleOption

// Clean, balanced Google Fonts Noto Naskh Arabic (v44, static weights 400/500/600/700) —
// neat, smooth, modern Mushaf-grade readability across all 6,236 Quran ayahs, Harakat/Tashkeel,
// waqf marks (ۖ ۗ ۘ ۙ ۚ ۛ ۜ), silent rounded zero (۟ U+06DF), low meem (ۭ U+06ED),
// ayah rosette (۝ U+06DD), honorifics (ﷺ ﷻ ﷽), and Urdu characters (zero missing/placeholder glyphs).
val NotoNaskhArabicFamily = FontFamily(
    Font(R.font.noto_naskh_arabic, FontWeight.Thin),
    Font(R.font.noto_naskh_arabic, FontWeight.ExtraLight),
    Font(R.font.noto_naskh_arabic, FontWeight.Light),
    Font(R.font.noto_naskh_arabic, FontWeight.Normal),
    Font(R.font.noto_naskh_arabic_medium, FontWeight.Medium),
    Font(R.font.noto_naskh_arabic_semibold, FontWeight.SemiBold),
    Font(R.font.noto_naskh_arabic_bold, FontWeight.Bold),
    Font(R.font.noto_naskh_arabic_bold, FontWeight.ExtraBold),
    Font(R.font.noto_naskh_arabic_bold, FontWeight.Black)
)

// Amiri (Google Fonts v30, 400/700) retained as secondary calligraphic family.
val AmiriArabicFontFamily = FontFamily(
    Font(R.font.amiri, FontWeight.Thin),
    Font(R.font.amiri, FontWeight.ExtraLight),
    Font(R.font.amiri, FontWeight.Light),
    Font(R.font.amiri, FontWeight.Normal),
    Font(R.font.amiri_bold, FontWeight.Medium),
    Font(R.font.amiri_bold, FontWeight.SemiBold),
    Font(R.font.amiri_bold, FontWeight.Bold),
    Font(R.font.amiri_bold, FontWeight.ExtraBold),
    Font(R.font.amiri_bold, FontWeight.Black)
)

// Scheherazade New retained as an optional static resource family.
val ScheherazadeNewFontFamily = FontFamily(
    Font(R.font.scheherazade_new, FontWeight.Normal),
    Font(R.font.scheherazade_new_medium, FontWeight.Medium),
    Font(R.font.scheherazade_new_semibold, FontWeight.SemiBold),
    Font(R.font.scheherazade_new_bold, FontWeight.Bold)
)

// Primary neat & clean Arabic family for all Quranic verses, headings, Duas, Hadith, and Islamic content.
val QuranUthmaniFontFamily = NotoNaskhArabicFamily

// Primary app-wide alias used across Quran, Duas, Hadith, Tasbeeh, Asma, Prophets, Shifa, Huqooq, Seerah, Hajj, Ramadan, Academy
val QuranNaskhFontFamily = QuranUthmaniFontFamily

val AmiriQuranFontFamily = FontFamily(
    Font(R.font.amiri_quran, FontWeight.Normal),
    Font(R.font.amiri_quran, FontWeight.Medium),
    Font(R.font.amiri_quran, FontWeight.SemiBold),
    Font(R.font.amiri_quran, FontWeight.Bold)
)

val ArabicLocaleList = LocaleList("ar")

val QuranArabicLineHeightStyle = LineHeightStyle(
    alignment = LineHeightStyle.Alignment.Center,
    trim = LineHeightStyle.Trim.None
)

// Official Google Fonts Noto Nastaliq Urdu (bundled locally for 100% offline rendering & zero font flashing).
// Uses the authentic Bold (700) typeface across all weights so Nastaliq calligraphy is thick, crisp, and easy to read.
val NotoNastaliqUrduFontFamily = FontFamily(
    Font(R.font.noto_nastaliq_urdu_bold, FontWeight.Thin),
    Font(R.font.noto_nastaliq_urdu_bold, FontWeight.ExtraLight),
    Font(R.font.noto_nastaliq_urdu_bold, FontWeight.Light),
    Font(R.font.noto_nastaliq_urdu_bold, FontWeight.Normal),
    Font(R.font.noto_nastaliq_urdu_bold, FontWeight.Medium),
    Font(R.font.noto_nastaliq_urdu_bold, FontWeight.SemiBold),
    Font(R.font.noto_nastaliq_urdu_bold, FontWeight.Bold),
    Font(R.font.noto_nastaliq_urdu_bold, FontWeight.ExtraBold),
    Font(R.font.noto_nastaliq_urdu_bold, FontWeight.Black)
)

// Keep clean vertical Nastaliq breathing room above and below every line (Trim.None + Alignment.Center)
// so tall Urdu ascenders, descenders, and ﷺ ligatures never collide between consecutive lines or heading/body blocks.
@Suppress("DEPRECATION")
val UrduPlatformTextStyle = PlatformTextStyle(includeFontPadding = false)

val UrduLineHeightStyle = LineHeightStyle(
    alignment = LineHeightStyle.Alignment.Center,
    trim = LineHeightStyle.Trim.None
)

/**
 * Warms the local Noto Nastaliq Urdu font resources into Android's Typeface cache at startup
 * so Urdu text renders immediately without font flashing.
 */
fun preloadUrduFonts(context: Context) {
    val appCtx = context.applicationContext
    // NotoNastaliqUrduFontFamily maps all weights to noto_nastaliq_urdu_bold; only preload this single font.
    runCatching { ResourcesCompat.getFont(appCtx, R.font.noto_nastaliq_urdu_bold) }
}

/**
 * Returns true if the given string contains Urdu-specific Nastaliq characters
 * (e.g. ٹ پ چ ڈ ڑ ک گ ں ھ ہ ی ے ۔) or Perso-Arabic script in Urdu contexts.
 */
fun containsUrduScript(text: String): Boolean {
    if (text.isEmpty()) return false
    if (text.contains("اردو")) return true
    for (ch in text) {
        when (ch) {
            '\u0679', // ٹ
            '\u067E', // پ
            '\u0686', // چ
            '\u0688', // ڈ
            '\u0691', // ڑ
            '\u0698', // ژ
            '\u06A9', // ک
            '\u06AF', // گ
            '\u06BA', // ں
            '\u06BE', // ھ
            '\u06C1', // ہ
            '\u06C2', // ۂ
            '\u06C3', // ۃ
            '\u06CC', // ی
            '\u06D2', // ے
            '\u06D3', // ۓ
            '\u06D4'  // ۔
            -> return true
        }
    }
    return false
}

/**
 * Returns true if text contains any Arabic/Urdu script characters.
 */
fun containsPersoArabicScript(text: String): Boolean {
    if (text.isEmpty()) return false
    for (ch in text) {
        if (ch in '\u0600'..'\u06FF' || ch in '\u0750'..'\u077F' ||
            ch in '\uFB50'..'\uFDFF' || ch in '\uFE70'..'\uFEFF'
        ) {
            return true
        }
    }
    return false
}

/**
 * Builds an authentic Noto Nastaliq Urdu TextStyle with proper RTL shaping, zero letter-spacing
 * (to preserve connected Nastaliq ligatures), and generous vertical line height so lines never overlap.
 */
fun urduTextStyle(
    base: TextStyle,
    fontSizeSp: Float? = null,
    lineHeightMultiplier: Float = 2.32f,
    forceRtl: Boolean = true
): TextStyle {
    val resolvedFontSize = fontSizeSp?.sp ?: base.fontSize
    // Ensure generous Nastaliq vertical separation (Noto Nastaliq glyph box is ~2.3x em)
    val safeMultiplier = if (lineHeightMultiplier >= 1.75f) {
        maxOf(lineHeightMultiplier, 2.30f)
    } else {
        maxOf(lineHeightMultiplier, 1.75f)
    }
    val resolvedLineHeight = if (resolvedFontSize.isSp) {
        (resolvedFontSize.value * safeMultiplier).sp
    } else {
        base.lineHeight
    }
    return base.copy(
        color = NoorPureBlack,
        fontFamily = NotoNastaliqUrduFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = resolvedFontSize,
        lineHeight = resolvedLineHeight,
        letterSpacing = 0.sp,
        textDirection = if (forceRtl) TextDirection.Rtl else TextDirection.ContentOrRtl,
        platformStyle = UrduPlatformTextStyle,
        lineHeightStyle = UrduLineHeightStyle
    )
}

/**
 * Applies Noto Nastaliq Urdu automatically whenever the active app language is Urdu OR
 * the dynamically loaded text itself contains Urdu script (e.g., Urdu lectures/podcasts,
 * Urdu Quran translations, or the "اردو" language label while the app UI is in English).
 * Preserves English and Arabic typography unchanged for non-Urdu text.
 */
fun adaptiveUrduTextStyle(
    text: String,
    base: TextStyle,
    activeLanguage: AppLanguage,
    fontSizeSp: Float? = null,
    nonUrduLineHeightSp: Float? = null,
    urduLineHeightMultiplier: Float = 2.32f,
    forceUrdu: Boolean = false
): TextStyle {
    val isUrdu = forceUrdu || activeLanguage == AppLanguage.URDU || containsUrduScript(text)
    if (isUrdu) {
        return urduTextStyle(
            base = base,
            fontSizeSp = fontSizeSp,
            lineHeightMultiplier = urduLineHeightMultiplier,
            forceRtl = false
        )
    }
    val resolvedSize = fontSizeSp?.sp ?: base.fontSize
    val resolvedLineHeight = nonUrduLineHeightSp?.sp ?: base.lineHeight
    return base.copy(
        color = NoorPureBlack,
        fontSize = resolvedSize,
        lineHeight = resolvedLineHeight
    )
}

fun resolveArabicFontFamily(option: ArabicFontOption): FontFamily {
    return when (option) {
        ArabicFontOption.AMIRI -> QuranUthmaniFontFamily
        ArabicFontOption.NOTO_NASKH -> NotoNaskhArabicFamily
        ArabicFontOption.SYSTEM -> FontFamily.Default
    }
}

/**
 * Converts Western digits to classic Arabic-Indic numerals (٠١٢٣٤٥٦٧٨٩) so the
 * Rasm-e-Uthmani ayah rosette (۝) encloses the verse number authentically like Mushaf al-Madinah.
 */
fun toArabicIndicDigits(number: Int): String {
    val arabicDigits = charArrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
    return number.toString().map { ch ->
        if (ch in '0'..'9') arabicDigits[ch - '0'] else ch
    }.joinToString("")
}

/**
 * Formats a Quran ayah end rosette marker using the standard Unicode End of Ayah sign (۝ U+06DD)
 * followed by Arabic-Indic numerals so Scheherazade New/Amiri/Noto Naskh enclose the verse number cleanly.
 */
fun formatAyahEndMarker(number: Int): String = "\u06DD${toArabicIndicDigits(number)}"

/**
 * Builds a neat, clean Arabic Quran TextStyle with:
 * - Noto Naskh Arabic (smooth, balanced, crystal-clear Harakat & waqf positioning)
 * - localeList = LocaleList("ar") (Jetpack Compose equivalent of lang="ar")
 * - textDirection = TextDirection.Rtl (RTL shaping)
 * - letterSpacing = 0.sp (keeps cursive ligatures and Tashkeel cleanly aligned)
 * - lineHeight >= 2.2x fontSize so zabar, zer, pesh, shadda, maddah & waqf never overlap
 */
fun quranArabicTextStyle(
    base: TextStyle,
    fontSizeSp: Float,
    lineHeightMultiplier: Float = 2.2f,
    fontWeight: FontWeight = FontWeight.Medium,
    fontFamily: FontFamily = QuranUthmaniFontFamily
): TextStyle {
    val safeMultiplier = maxOf(lineHeightMultiplier, 2.2f)
    return base.copy(
        fontFamily = fontFamily,
        fontWeight = fontWeight,
        fontSize = fontSizeSp.sp,
        lineHeight = (fontSizeSp * safeMultiplier).sp,
        letterSpacing = 0.sp,
        textDirection = TextDirection.Rtl,
        localeList = ArabicLocaleList,
        lineHeightStyle = QuranArabicLineHeightStyle
    )
}

/**
 * Renders Quranic Arabic text inside an explicit RTL container (equivalent of dir="rtl")
 * with Arabic locale metadata (equivalent of lang="ar"), zero letter spacing, and >= 2.2 line height.
 */
@Composable
fun QuranArabicText(
    text: String,
    fontSizeSp: Float,
    modifier: Modifier = Modifier,
    lineHeightMultiplier: Float = 2.2f,
    fontWeight: FontWeight = FontWeight.Medium,
    color: Color = NoorPureBlack,
    textAlign: TextAlign = TextAlign.Start,
    baseStyle: TextStyle = LocalTextStyle.current
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Text(
            text = text,
            style = quranArabicTextStyle(
                base = baseStyle,
                fontSizeSp = fontSizeSp,
                lineHeightMultiplier = lineHeightMultiplier,
                fontWeight = fontWeight
            ),
            color = color,
            textAlign = textAlign,
            modifier = modifier
        )
    }
}

fun buildAppTypography(
    scale: Float = 1.0f,
    fontStyle: UiFontStyleOption = UiFontStyleOption.DEFAULT,
    language: AppLanguage = AppLanguage.ENGLISH
): Typography {
    val s = scale.coerceIn(0.85f, 1.35f)
    val isArabicUi = language == AppLanguage.ARABIC
    val isUrduUi = language == AppLanguage.URDU

    val family = when {
        isArabicUi -> QuranUthmaniFontFamily
        isUrduUi -> NotoNastaliqUrduFontFamily
        else -> when (fontStyle) {
            UiFontStyleOption.SERIF -> FontFamily.Serif
            UiFontStyleOption.SANS_CLEAN -> FontFamily.SansSerif
            UiFontStyleOption.DEFAULT -> FontFamily.Default
        }
    }

    fun style(
        baseFontSize: Float,
        baseLineHeight: Float,
        weight: FontWeight,
        urduSizeFactor: Float = 0.92f,
        urduLineHeightRatio: Float = 2.35f
    ): TextStyle {
        return if (isUrduUi) {
            val fs = baseFontSize * urduSizeFactor * s
            val urduBoldWeight = if (weight >= FontWeight.SemiBold) FontWeight.ExtraBold else FontWeight.Bold
            TextStyle(
                color = NoorPureBlack,
                fontFamily = NotoNastaliqUrduFontFamily,
                fontWeight = urduBoldWeight,
                fontSize = fs.sp,
                lineHeight = (fs * urduLineHeightRatio).sp,
                letterSpacing = 0.sp,
                textDirection = TextDirection.ContentOrRtl,
                platformStyle = UrduPlatformTextStyle,
                lineHeightStyle = UrduLineHeightStyle
            )
        } else {
            val lhMult = if (isArabicUi) 1.22f else 1.0f
            TextStyle(
                color = NoorPureBlack,
                fontFamily = family,
                fontWeight = weight,
                fontSize = (baseFontSize * s).sp,
                lineHeight = (baseLineHeight * s * lhMult).sp,
                letterSpacing = 0.sp
            )
        }
    }

    return Typography(
        displayLarge = style(57f, 64f, FontWeight.Bold, urduSizeFactor = 0.80f, urduLineHeightRatio = 1.80f),
        displayMedium = style(45f, 52f, FontWeight.Bold, urduSizeFactor = 0.80f, urduLineHeightRatio = 1.85f),
        displaySmall = style(36f, 44f, FontWeight.Bold, urduSizeFactor = 0.82f, urduLineHeightRatio = 1.90f),
        headlineLarge = style(32f, 40f, FontWeight.Bold, urduSizeFactor = 0.82f, urduLineHeightRatio = 1.95f),
        headlineMedium = style(28f, 36f, FontWeight.Bold, urduSizeFactor = 0.82f, urduLineHeightRatio = 2.00f),
        headlineSmall = style(24f, 32f, FontWeight.Bold, urduSizeFactor = 0.84f, urduLineHeightRatio = 2.05f),
        titleLarge = style(20f, 28f, FontWeight.Bold, urduSizeFactor = 0.88f, urduLineHeightRatio = 2.10f),
        titleMedium = style(16f, 24f, FontWeight.SemiBold, urduSizeFactor = 0.90f, urduLineHeightRatio = 2.20f),
        titleSmall = style(14f, 20f, FontWeight.SemiBold, urduSizeFactor = 0.92f, urduLineHeightRatio = 2.22f),
        bodyLarge = style(16f, 24f, FontWeight.Normal, urduSizeFactor = 0.91f, urduLineHeightRatio = 2.38f),
        bodyMedium = style(14f, 20f, FontWeight.Normal, urduSizeFactor = 0.92f, urduLineHeightRatio = 2.40f),
        bodySmall = style(12f, 16f, FontWeight.Normal, urduSizeFactor = 0.94f, urduLineHeightRatio = 2.42f),
        labelLarge = style(14f, 20f, FontWeight.Medium, urduSizeFactor = 0.89f, urduLineHeightRatio = 2.05f),
        labelMedium = style(12f, 16f, FontWeight.Medium, urduSizeFactor = 0.92f, urduLineHeightRatio = 2.10f),
        labelSmall = style(11f, 16f, FontWeight.Medium, urduSizeFactor = 0.93f, urduLineHeightRatio = 2.18f)
    )
}

// Default unscaled baseline typography for any direct legacy references
val Typography = buildAppTypography()
