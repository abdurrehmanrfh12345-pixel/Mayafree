package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Qv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1750Qv0 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final C1646Pv0 j;
    public boolean k;

    public C1750Qv0(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        String str2 = (i2 & 1) != 0 ? "" : str;
        long j2 = (i2 & 32) != 0 ? ZK.h : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        this.a = str2;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = j2;
        this.g = i3;
        this.h = z;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        C1646Pv0 c1646Pv0 = new C1646Pv0(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = c1646Pv0;
        arrayList.add(c1646Pv0);
    }

    public static void a(C1750Qv0 c1750Qv0, List list, String str, AbstractC1321Ms abstractC1321Ms, float f, AbstractC1321Ms abstractC1321Ms2, float f2, float f3, int i, int i2, float f4, int i3) {
        int i4;
        int i5;
        if ((i3 & 2) != 0) {
            int i6 = AbstractC8936yt2.a;
        }
        String str2 = (i3 & 4) != 0 ? "" : str;
        float f5 = (i3 & 16) != 0 ? 1.0f : f;
        AbstractC1321Ms abstractC1321Ms3 = (i3 & 32) != 0 ? null : abstractC1321Ms2;
        float f6 = (i3 & 64) != 0 ? 1.0f : f2;
        float f7 = (i3 & 128) != 0 ? 0.0f : f3;
        if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
            int i7 = AbstractC8936yt2.a;
            i4 = 0;
        } else {
            i4 = i;
        }
        if ((i3 & 512) != 0) {
            int i8 = AbstractC8936yt2.a;
            i5 = 0;
        } else {
            i5 = i2;
        }
        float f8 = (i3 & 1024) != 0 ? 4.0f : f4;
        c1750Qv0.c();
        ((C1646Pv0) AbstractC6454oy.d(c1750Qv0.i, 1)).j.add(new C0393Dt2(str2, list, 0, abstractC1321Ms, f5, abstractC1321Ms3, f6, f7, i4, i5, f8, 0.0f, 1.0f, 0.0f));
    }

    public final C1854Rv0 b() {
        c();
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.size() <= 1) {
                C1646Pv0 c1646Pv0 = this.j;
                C1854Rv0 c1854Rv0 = new C1854Rv0(this.a, this.b, this.c, this.d, this.e, new C8686xt2(c1646Pv0.a, c1646Pv0.b, c1646Pv0.c, c1646Pv0.d, c1646Pv0.e, c1646Pv0.f, c1646Pv0.g, c1646Pv0.h, c1646Pv0.i, c1646Pv0.j), this.f, this.g, this.h);
                this.k = true;
                return c1854Rv0;
            }
            c();
            C1646Pv0 c1646Pv02 = (C1646Pv0) arrayList.remove(arrayList.size() - 1);
            ((C1646Pv0) AbstractC6454oy.d(arrayList, 1)).j.add(new C8686xt2(c1646Pv02.a, c1646Pv02.b, c1646Pv02.c, c1646Pv02.d, c1646Pv02.e, c1646Pv02.f, c1646Pv02.g, c1646Pv02.h, c1646Pv02.i, c1646Pv02.j));
        }
    }

    public final void c() {
        if (!this.k) {
            return;
        }
        EX2.e("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    }
}
