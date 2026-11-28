package defpackage;

import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* renamed from: b61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2985b61 {
    public static final List a;
    public static final O31 b;

    static {
        O31 o31 = new O31("midnight", "Midnight", "The original. Calm near-black blue, one clear accent.", R.string.shell_theme_palette_midnight, R.string.shell_theme_palette_midnight_blurb, AbstractC5216k03.d(4278915104L), AbstractC5216k03.d(4279310375L), AbstractC5216k03.d(4279573551L), AbstractC5216k03.d(4279903031L), AbstractC5216k03.d(4280693581L), AbstractC5216k03.d(4283399423L), AbstractC5216k03.d(4285442303L), AbstractC5216k03.d(4294937088L), AbstractC5216k03.d(4280468830L), AbstractC5216k03.d(4293870660L), AbstractC5216k03.d(4294507260L), AbstractC5216k03.d(4287931320L), AbstractC5216k03.d(4284773515L), AbstractC5216k03.d(4279047204L), false);
        O31 o312 = new O31("obsidian", "Obsidian", "Neutral greys, one cold accent. The most restrained option.", R.string.shell_theme_palette_obsidian, R.string.shell_theme_palette_obsidian_blurb, AbstractC5216k03.d(4278848012L), AbstractC5216k03.d(4279242771L), AbstractC5216k03.d(4279505944L), AbstractC5216k03.d(4280032289L), AbstractC5216k03.d(4281019187L), AbstractC5216k03.d(4285430783L), AbstractC5216k03.d(4288324607L), AbstractC5216k03.d(4292911152L), AbstractC5216k03.d(4282364543L), AbstractC5216k03.d(4292891232L), AbstractC5216k03.d(4294243574L), AbstractC5216k03.d(4288453800L), AbstractC5216k03.d(4285164150L), AbstractC5216k03.d(4278979599L), false);
        O31 o313 = new O31("nocturne", "Nocturne", "Deep indigo with a violet accent. Warmer, still quiet.", R.string.shell_theme_palette_nocturne, R.string.shell_theme_palette_nocturne_blurb, AbstractC5216k03.d(4278979096L), AbstractC5216k03.d(4279373602L), AbstractC5216k03.d(4279702058L), AbstractC5216k03.d(4280227894L), AbstractC5216k03.d(4281477710L), AbstractC5216k03.d(4287323382L), AbstractC5216k03.d(4289170426L), AbstractC5216k03.d(4294286859L), AbstractC5216k03.d(4281652121L), AbstractC5216k03.d(4294472049L), AbstractC5216k03.d(4294374399L), AbstractC5216k03.d(4288648384L), AbstractC5216k03.d(4285424528L), AbstractC5216k03.d(4279110428L), false);
        O31 o314 = new O31("ember", "Ember", "Warm carbon and amber. High contrast, reads well at night.", R.string.shell_theme_palette_ember, R.string.shell_theme_palette_ember_blurb, AbstractC5216k03.d(4279176459L), AbstractC5216k03.d(4279636752L), AbstractC5216k03.d(4279965460L), AbstractC5216k03.d(4280557081L), AbstractC5216k03.d(4282003498L), AbstractC5216k03.d(4294942533L), AbstractC5216k03.d(4294951019L), AbstractC5216k03.d(4294946848L), AbstractC5216k03.d(4283096704L), AbstractC5216k03.d(4294071631L), AbstractC5216k03.d(4294637298L), AbstractC5216k03.d(4289766038L), AbstractC5216k03.d(4286345061L), AbstractC5216k03.d(4279373837L), false);
        O31 o315 = new O31("abyss", "Abyss", "Deep teal and cyan. Cool, clinical, very dark.", R.string.shell_theme_palette_abyss, R.string.shell_theme_palette_abyss_blurb, AbstractC5216k03.d(4278587924L), AbstractC5216k03.d(4278852126L), AbstractC5216k03.d(4279116070L), AbstractC5216k03.d(4279511857L), AbstractC5216k03.d(4280303688L), AbstractC5216k03.d(4281193663L), AbstractC5216k03.d(4284410580L), AbstractC5216k03.d(4294688548L), AbstractC5216k03.d(4281652121L), AbstractC5216k03.d(4294668677L), AbstractC5216k03.d(4293917433L), AbstractC5216k03.d(4287408556L), AbstractC5216k03.d(4284447615L), AbstractC5216k03.d(4278720026L), false);
        O31 o316 = new O31("rosewood", "Rosewood", "Warm plum and rose. The softest of the dark themes.", R.string.shell_theme_palette_rosewood, R.string.shell_theme_palette_rosewood_blurb, AbstractC5216k03.d(4279503376L), AbstractC5216k03.d(4280028951L), AbstractC5216k03.d(4280423196L), AbstractC5216k03.d(4281080100L), AbstractC5216k03.d(4282722360L), AbstractC5216k03.d(4294668677L), AbstractC5216k03.d(4294812847L), AbstractC5216k03.d(4294286859L), AbstractC5216k03.d(4281652121L), AbstractC5216k03.d(4293870660L), AbstractC5216k03.d(4294833399L), AbstractC5216k03.d(4290222758L), AbstractC5216k03.d(4287064438L), AbstractC5216k03.d(4279700498L), false);
        O31 o317 = new O31("daylight", "Daylight", "Light background. Every screen was designed dark, so expect rough edges.", R.string.shell_theme_palette_daylight, R.string.shell_theme_palette_daylight_blurb, AbstractC5216k03.d(4294375418L), AbstractC5216k03.d(4294967295L), AbstractC5216k03.d(4294967295L), AbstractC5216k03.d(4293980919L), AbstractC5216k03.d(4292665834L), AbstractC5216k03.d(4280640491L), AbstractC5216k03.d(4282090230L), AbstractC5216k03.d(4290930442L), AbstractC5216k03.d(4279599165L), AbstractC5216k03.d(4292617766L), AbstractC5216k03.d(4279179050L), AbstractC5216k03.d(4284180086L), AbstractC5216k03.d(4288325044L), AbstractC5216k03.d(4293915126L), true);
        long j = AbstractC7277sG.a;
        O31 o318 = new O31("clay_navy", "Clay Navy", "Deep navy, neon blue, puffy 3D clay tiles.", R.string.shell_theme_palette_clay, R.string.shell_theme_palette_clay_blurb, j, AbstractC5216k03.d(4279771210L), AbstractC5216k03.d(4280759135L), AbstractC5216k03.d(4281417331L), AbstractC5216k03.d(4281022315L), AbstractC7277sG.h, AbstractC7277sG.d, AbstractC5216k03.d(4294947934L), AbstractC7277sG.e, AbstractC5216k03.d(4294929290L), AbstractC7277sG.b, AbstractC7277sG.c, AbstractC5216k03.d(4285233320L), j, false);
        long j2 = AbstractC6278oG.a;
        O31 o319 = new O31("clay_day", "Clay Day", "Soft blue-white, blue items, puffy 3D clay tiles.", R.string.shell_theme_palette_clay_day, R.string.shell_theme_palette_clay_day_blurb, j2, AbstractC5216k03.d(4292074994L), AbstractC5216k03.d(4294507263L), AbstractC5216k03.d(4294967295L), AbstractC5216k03.d(4291022568L), AbstractC6278oG.h, AbstractC6278oG.d, AbstractC5216k03.d(4292901632L), AbstractC6278oG.e, AbstractC5216k03.d(4292425310L), AbstractC6278oG.b, AbstractC6278oG.c, AbstractC5216k03.d(4288325060L), j2, true);
        a = TK.m(o318, o319, o31, o312, o313, o314, o315, o316, o317);
        b = o319;
    }

    public static O31 a(String str) {
        Object obj;
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((O31) obj).a, str)) {
                break;
            }
        }
        O31 o31 = (O31) obj;
        return o31 == null ? b : o31;
    }
}
