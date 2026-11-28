package defpackage;

import java.util.regex.Pattern;

/* renamed from: dH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3528dH implements InterfaceC4498h82 {
    public static final C5744m71 c;
    public final String a;
    public final String b;

    static {
        Pattern pattern = C5744m71.d;
        c = AbstractC7583tU.c("application/json; charset=utf-8");
    }

    public C3528dH(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.InterfaceC4498h82
    public final Object a(String str, CS cs) {
        return KX2.h(AbstractC7349sY.b, new C3277cH(this, str, null), cs);
    }
}
