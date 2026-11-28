package defpackage;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.Locale;
import java.util.Set;

/* renamed from: jG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5029jG1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5029jG1(CS cs, Context context, String str) {
        super(2, cs);
        this.R = str;
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5029jG1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5029jG1(cs, this.S, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4242g71 c;
        LX2.c(obj);
        Set set = AbstractC3526dG1.a;
        String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(this.R).toString(), '\"', '\'', '`')).toString();
        int length = obj2.length();
        AbstractC3086bV2 abstractC3086bV2 = C2774aG1.b;
        if (length != 0) {
            if (V61.b(obj2)) {
                abstractC3086bV2 = new C3275cG1(obj2);
            } else if (AbstractC2396Xa2.u(obj2, "content://", false)) {
                abstractC3086bV2 = new XF1(obj2);
            } else if (V61.c(obj2)) {
                String e = V61.e(obj2);
                abstractC3086bV2 = e != null ? new C3025bG1(e) : new YF1(obj2);
            } else if (!AbstractC3526dG1.a(obj2)) {
                String obj3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.j0(obj2, '/', obj2)).toString();
                if (obj3.length() != 0 && !AbstractC3526dG1.a(obj3)) {
                    abstractC3086bV2 = new ZF1(obj3);
                }
            }
        }
        if (abstractC3086bV2 instanceof C3275cG1) {
            StringBuilder sb = new StringBuilder("'");
            String str = ((C3275cG1) abstractC3086bV2).b;
            return new C6030nG1(AbstractC5894mj.n(sb, str, "' Termux ke private folder me hai — use sirf Termux khol sakta hai, Instagram ya Facebook nahi. Pehle termux_run se video ko internal storage me copy karo (jaise: cp ", str, " /sdcard/Maya/), phir post_to_social ko us naye path ke saath dobara chalao."), "needs_input");
        }
        if (abstractC3086bV2 instanceof YF1) {
            return new C6030nG1(AbstractC6454oy.g(new StringBuilder("'"), ((YF1) abstractC3086bV2).b, "' phone ke internal storage ka path nahi hai — reel sirf /sdcard (internal storage) ke andar ki video se ban sakti hai. Video ko wahan copy karke uska path do."), "needs_input");
        }
        IG1 ig1 = IG1.i;
        int i = Build.VERSION.SDK_INT;
        Context context = this.S;
        if (i < 34 ? i < 33 ? RQ2.b(context, "android.permission.READ_EXTERNAL_STORAGE") != 0 : RQ2.b(context, "android.permission.READ_MEDIA_VIDEO") != 0 : !(RQ2.b(context, "android.permission.READ_MEDIA_VIDEO") == 0 || RQ2.b(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
            return new C6030nG1("Gallery/files ki permission OFF hai — Settings > Permissions me 'Gallery & files' allow kar do, phir main video dhoondh ke reel daal dungi.", "needs_permission");
        }
        C4493h71 c4493h71 = new C4493h71(context);
        if (abstractC3086bV2 instanceof C3025bG1) {
            String str2 = ((C3025bG1) abstractC3086bV2).b;
            c = c4493h71.e(str2);
            if (c == null) {
                return new C6030nG1(AbstractC1815Rl1.g("Is path pe koi video nahi mili: ", str2, " — naam aur folder dobara check karo (find_files ya termux_run se ls kar sakti ho). Kuch post nahi kiya."), "not_found");
            }
        } else if (abstractC3086bV2 instanceof XF1) {
            String str3 = ((XF1) abstractC3086bV2).b;
            c = c4493h71.e(str3);
            if (c == null) {
                return new C6030nG1(AbstractC1815Rl1.g("Is path pe koi video nahi mili: ", str3, " — naam aur folder dobara check karo (find_files ya termux_run se ls kar sakti ho). Kuch post nahi kiya."), "not_found");
            }
        } else {
            boolean z = abstractC3086bV2 instanceof ZF1;
            EnumC3991f71 enumC3991f71 = EnumC3991f71.O;
            if (z) {
                String str4 = ((ZF1) abstractC3086bV2).b;
                c = c4493h71.c(str4, enumC3991f71);
                if (c == null) {
                    return new C6030nG1(AbstractC1815Rl1.g("'", str4, "' naam ki koi video gallery ya storage me nahi mili. Poora path do (jaise Maya/clip.mp4) ya find_files se sahi naam dekh lo. Kuch post nahi kiya."), "not_found");
                }
            } else {
                c = c4493h71.c("", enumC3991f71);
                if (c == null) {
                    return new C6030nG1("Phone me koi video mili hi nahi — reel kis se banaun? Kuch post nahi kiya.", "not_found");
                }
            }
        }
        String str5 = c.d;
        boolean u = AbstractC2396Xa2.u(str5, "video/", false);
        String str6 = c.a;
        if (!u && !AbstractC2396Xa2.u(V61.d(str6), "video/", false)) {
            return new C6030nG1(AT0.i("'", str6, "' video nahi hai (", str5, ") — reel sirf video se banti hai. Photo ke liye post_photo_to_social use karo."), "needs_input");
        }
        File file = W5.a;
        W5.c("SOCIAL reel video found by=".concat(abstractC3086bV2.getClass().getSimpleName().toLowerCase(Locale.ROOT)));
        if (!AbstractC2396Xa2.u(str5, "video/", false)) {
            str5 = AbstractC2396Xa2.u(V61.d(str6), "video/", false) ? V61.d(str6) : "video/mp4";
        }
        return new C6280oG1(new C7029rG1(c.b, str6, str5), abstractC3086bV2);
    }
}
