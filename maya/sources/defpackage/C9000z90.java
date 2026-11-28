package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: z90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9000z90 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9000z90(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C9000z90 c9000z90 = (C9000z90) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c9000z90.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9000z90(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5751m90 c5751m90 = C5751m90.a;
        synchronized (C5751m90.h) {
            H30 h30 = H30.N;
            C5751m90.g(h30);
            C5751m90.j = h30;
        }
        P80 p80 = Y80.a;
        Context context = this.R;
        Y80.a();
        Y80.b();
        synchronized (D70.m) {
            try {
                D70 d70 = D70.n;
                if (d70 != null) {
                    D70.a(d70);
                }
                D70.n = null;
                D70 d702 = D70.p;
                if (d702 != null) {
                    D70.a(d702);
                }
                D70.p = null;
                D70.o = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        File[] listFiles = new File(context.getApplicationContext().getFilesDir(), "face_models").listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        M92 m92 = Y80.e;
        S80 s80 = S80.a;
        m92.getClass();
        m92.j(null, s80);
        M92 m922 = Y80.i;
        m922.getClass();
        m922.j(null, s80);
        this.R.getSharedPreferences("maya_faces", 0).edit().remove("consent_v1").apply();
        return C0589Fq2.a;
    }
}
