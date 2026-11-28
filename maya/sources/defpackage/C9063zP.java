package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* renamed from: zP, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C9063zP {
    public static final C9063zP e;
    public static final C9063zP f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        UF uf = UF.r;
        UF uf2 = UF.s;
        UF uf3 = UF.t;
        UF uf4 = UF.l;
        UF uf5 = UF.n;
        UF uf6 = UF.m;
        UF uf7 = UF.o;
        UF uf8 = UF.q;
        UF uf9 = UF.p;
        UF[] ufArr = {uf, uf2, uf3, uf4, uf5, uf6, uf7, uf8, uf9, UF.j, UF.k, UF.h, UF.i, UF.f, UF.g, UF.e};
        C8813yP c8813yP = new C8813yP();
        c8813yP.b((UF[]) Arrays.copyOf(new UF[]{uf, uf2, uf3, uf4, uf5, uf6, uf7, uf8, uf9}, 9));
        EnumC5158jm2 enumC5158jm2 = EnumC5158jm2.TLS_1_3;
        EnumC5158jm2 enumC5158jm22 = EnumC5158jm2.TLS_1_2;
        c8813yP.e(enumC5158jm2, enumC5158jm22);
        c8813yP.d();
        c8813yP.a();
        C8813yP c8813yP2 = new C8813yP();
        c8813yP2.b((UF[]) Arrays.copyOf(ufArr, 16));
        c8813yP2.e(enumC5158jm2, enumC5158jm22);
        c8813yP2.d();
        e = c8813yP2.a();
        C8813yP c8813yP3 = new C8813yP();
        c8813yP3.b((UF[]) Arrays.copyOf(ufArr, 16));
        c8813yP3.e(enumC5158jm2, enumC5158jm22, EnumC5158jm2.TLS_1_1, EnumC5158jm2.TLS_1_0);
        c8813yP3.d();
        c8813yP3.a();
        f = new C9063zP(false, false, null, null);
    }

    public C9063zP(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(UF.b.v(str));
        }
        return SK.q0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !AbstractC1013Js2.j(strArr, sSLSocket.getEnabledProtocols(), C1891Se1.b)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || AbstractC1013Js2.j(strArr2, sSLSocket.getEnabledCipherSuites(), UF.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(AbstractC6817qP2.b(str));
        }
        return SK.q0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9063zP)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C9063zP c9063zP = (C9063zP) obj;
        boolean z = c9063zP.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        return !z2 || (Arrays.equals(this.c, c9063zP.c) && Arrays.equals(this.d, c9063zP.d) && this.b == c9063zP.b);
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
