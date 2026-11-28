package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* loaded from: classes.dex */
public final class YP {
    public final String a;
    public final String b;
    public final HP c;
    public final int d;
    public final String e;
    public final List f;
    public final String g;
    public final C2215Vh1 h;
    public final String i;
    public final List j;
    public final String k;
    public final String l;

    public YP(String str, String str2, HP hp, int i, String str3, List list, String str4, C2215Vh1 c2215Vh1, String str5, List list2, String str6, int i2) {
        c2215Vh1 = (i2 & 128) != 0 ? null : c2215Vh1;
        str5 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? null : str5;
        list2 = (i2 & 512) != 0 ? H30.N : list2;
        str6 = (i2 & 2048) != 0 ? null : str6;
        this.a = str;
        this.b = str2;
        this.c = hp;
        this.d = i;
        this.e = str3;
        this.f = list;
        this.g = str4;
        this.h = c2215Vh1;
        this.i = str5;
        this.j = list2;
        this.k = str;
        this.l = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YP)) {
            return false;
        }
        YP yp = (YP) obj;
        return TX2.b(this.a, yp.a) && TX2.b(this.b, yp.b) && this.c == yp.c && this.d == yp.d && TX2.b(this.e, yp.e) && TX2.b(this.f, yp.f) && TX2.b(this.g, yp.g) && TX2.b(this.h, yp.h) && TX2.b(this.i, yp.i) && TX2.b(this.j, yp.j) && TX2.b(this.k, yp.k) && TX2.b(this.l, yp.l);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC8232w42.d(this.f, AbstractC2628Zg2.i(AbstractC3637di0.i(this.d, (this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31)) * 31, 31), this.e, 31), 31), this.g, 31);
        C2215Vh1 c2215Vh1 = this.h;
        int hashCode = (i + (c2215Vh1 == null ? 0 : c2215Vh1.hashCode())) * 31;
        String str = this.i;
        int i2 = AbstractC2628Zg2.i(AbstractC8232w42.d(this.j, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31), this.k, 31);
        String str2 = this.l;
        return i2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectorSpec(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", category=");
        sb.append(this.c);
        sb.append(", auth=");
        int i = this.d;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "PASTE_TOKEN" : "DEVICE_FLOW" : "OAUTH_PKCE");
        sb.append(", tagline=");
        sb.append(this.e);
        sb.append(", abilities=");
        sb.append(this.f);
        sb.append(", permissionNote=");
        sb.append(this.g);
        sb.append(", oauth=");
        sb.append(this.h);
        sb.append(", tokenHelpUrl=");
        sb.append(this.i);
        sb.append(", setupSteps=");
        sb.append(this.j);
        sb.append(", icon=");
        sb.append(this.k);
        sb.append(", freeTierNote=");
        return AbstractC6454oy.g(sb, this.l, ")");
    }
}
