package defpackage;

import android.content.Context;
import android.hardware.SensorManager;
import android.view.inputmethod.BaseInputConnection;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import androidx.work.impl.WorkDatabase;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.terminal.TerminalReelActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* renamed from: mF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5776mF1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5776mF1(Object obj, int i) {
        super(0);
        this.O = i;
        this.P = obj;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [Qp1] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v27 */
    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        InterfaceC1761Qy u;
        int O;
        long size;
        long j;
        Iterator it;
        CS cs;
        CS cs2;
        C1727Qp1 c1727Qp1;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        ?? r1;
        Object[] objArr;
        int i;
        C5776mF1 c5776mF1 = this;
        int i2 = 6;
        char c = 7;
        int i3 = 0;
        boolean z = true;
        CS cs3 = null;
        switch (c5776mF1.O) {
            case 0:
                C7025rF1 c7025rF1 = (C7025rF1) c5776mF1.P;
                synchronized (c7025rF1.b) {
                    u = c7025rF1.u();
                    if (((EnumC5526lF1) c7025rF1.r.getValue()).compareTo(EnumC5526lF1.O) <= 0) {
                        Throwable th = c7025rF1.d;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th);
                        throw cancellationException;
                    }
                }
                if (u != null) {
                    u.k(C0589Fq2.a);
                }
                return C0589Fq2.a;
            case 1:
                C6796qK1 c6796qK1 = (C6796qK1) c5776mF1.P;
                ClassLoader classLoader = c6796qK1.b;
                ArrayList list = Collections.list(classLoader.getResources(""));
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    AbstractC8108va0 abstractC8108va0 = c6796qK1.c;
                    if (!hasNext) {
                        ArrayList list2 = Collections.list(classLoader.getResources("META-INF/MANIFEST.MF"));
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            String url = ((URL) it3.next()).toString();
                            if (AbstractC2396Xa2.u(url, "jar:file:", false) && (O = AbstractC1564Pa2.O(i2, url, "!", false)) != -1) {
                                String str = C5173jq1.O;
                                C5173jq1 q = C3180bt0.q(new File(URI.create(url.substring(4, O))));
                                LA0 f = abstractC8108va0.f(q);
                                try {
                                    size = f.size() - 22;
                                    j = 0;
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        PZ2.s(f, th2);
                                        throw th3;
                                    }
                                }
                                if (size < 0) {
                                    throw new IOException("not a zip: size=" + f.size());
                                }
                                long max = Math.max(size - 65536, 0L);
                                while (true) {
                                    PE1 pe1 = new PE1(f.d(size));
                                    try {
                                        if (pe1.H() == 101010256) {
                                            int d = pe1.d() & 65535;
                                            int d2 = pe1.d() & 65535;
                                            AbstractC8108va0 abstractC8108va02 = abstractC8108va0;
                                            long d3 = pe1.d() & 65535;
                                            if (d3 != (pe1.d() & 65535) || d != 0 || d2 != 0) {
                                                throw new IOException("unsupported zip: spanned");
                                            }
                                            it = it3;
                                            pe1.r(4L);
                                            int d4 = 65535 & pe1.d();
                                            C3230c50 c3230c50 = new C3230c50(d4, d3, pe1.H() & 4294967295L);
                                            pe1.g(d4);
                                            pe1.close();
                                            long j2 = size - 20;
                                            long j3 = 0;
                                            if (j2 > 0) {
                                                PE1 pe12 = new PE1(f.d(j2));
                                                try {
                                                    if (pe12.H() == 117853008) {
                                                        int H = pe12.H();
                                                        long Y = pe12.Y();
                                                        if (pe12.H() != 1 || H != 0) {
                                                            throw new IOException("unsupported zip: spanned");
                                                        }
                                                        PE1 pe13 = new PE1(f.d(Y));
                                                        try {
                                                            int H2 = pe13.H();
                                                            if (H2 != 101075792) {
                                                                throw new IOException("bad zip: expected " + LU2.d(101075792) + " but was " + LU2.d(H2));
                                                            }
                                                            pe13.r(12L);
                                                            int H3 = pe13.H();
                                                            int H4 = pe13.H();
                                                            long Y2 = pe13.Y();
                                                            if (Y2 != pe13.Y() || H3 != 0 || H4 != 0) {
                                                                throw new IOException("unsupported zip: spanned");
                                                            }
                                                            pe13.r(8L);
                                                            c3230c50 = new C3230c50(d4, Y2, pe13.Y());
                                                            PZ2.s(pe13, null);
                                                        } catch (Throwable th4) {
                                                            try {
                                                                throw th4;
                                                            } finally {
                                                            }
                                                        }
                                                    }
                                                    PZ2.s(pe12, null);
                                                } finally {
                                                    try {
                                                        throw th;
                                                    } finally {
                                                        PZ2.s(pe12, th);
                                                    }
                                                }
                                            }
                                            long j4 = c3230c50.c;
                                            ArrayList arrayList3 = new ArrayList();
                                            PE1 pe14 = new PE1(f.d(j4));
                                            try {
                                                long j5 = c3230c50.b;
                                                while (j3 < j5) {
                                                    C3030bH2 e = LU2.e(pe14);
                                                    long j6 = j5;
                                                    if (e.g >= j4) {
                                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                                    }
                                                    C5173jq1 c5173jq1 = C6796qK1.e;
                                                    if (C1310Mp0.d(e.a)) {
                                                        arrayList3.add(e);
                                                    }
                                                    j3++;
                                                    j5 = j6;
                                                }
                                                cs = null;
                                                PZ2.s(pe14, null);
                                                abstractC8108va0 = abstractC8108va02;
                                                C3280cH2 c3280cH2 = new C3280cH2(q, abstractC8108va0, LU2.c(arrayList3));
                                                PZ2.s(f, null);
                                                cs2 = new C1727Qp1(c3280cH2, C6796qK1.e);
                                            } catch (Throwable th5) {
                                            }
                                            throw th2;
                                        }
                                        long j7 = j;
                                        Iterator it4 = it3;
                                        CS cs4 = cs3;
                                        pe1.close();
                                        size--;
                                        if (size < max) {
                                            throw new IOException("not a zip: end of central directory signature not found");
                                        }
                                        cs3 = cs4;
                                        it3 = it4;
                                        j = j7;
                                    } catch (Throwable th6) {
                                        pe1.close();
                                        throw th6;
                                    }
                                }
                            } else {
                                it = it3;
                                CS cs5 = cs3;
                                cs = cs5;
                                cs2 = cs5;
                            }
                            if (cs2 != null) {
                                arrayList2.add(cs2);
                            }
                            cs3 = cs;
                            it3 = it;
                            i2 = 6;
                        }
                        return SK.d0(arrayList2, arrayList);
                    }
                    URL url2 = (URL) it2.next();
                    if (TX2.b(url2.getProtocol(), "file")) {
                        String str2 = C5173jq1.O;
                        c1727Qp1 = new C1727Qp1(abstractC8108va0, C3180bt0.q(new File(url2.toURI())));
                    } else {
                        c1727Qp1 = null;
                    }
                    if (c1727Qp1 != null) {
                        arrayList.add(c1727Qp1);
                    }
                }
                break;
            case 2:
                C2802aN1 c2802aN1 = (C2802aN1) c5776mF1.P;
                InterfaceC7807uN1 interfaceC7807uN1 = c2802aN1.N;
                Object obj = c2802aN1.Q;
                if (obj != null) {
                    return interfaceC7807uN1.f(c2802aN1, obj);
                }
                throw new IllegalArgumentException("Value should be initialized".toString());
            case 3:
                return WO2.f((InterfaceC0713Gv2) c5776mF1.P);
            case 4:
                XO xo = ((MayaForegroundService) ((C0267Co0) ((U5) c5776mF1.P).c).b).Q;
                return Boolean.valueOf(xo != null && xo.g());
            case 5:
                C3356ca2 c3356ca2 = AbstractC3560dP.f;
                C7819uQ1 c7819uQ1 = (C7819uQ1) c5776mF1.P;
                c7819uQ1.o0.a = new C7087rV(new C0123Be0((PW) AbstractC8216w03.b(c7819uQ1, c3356ca2)));
                return C0589Fq2.a;
            case 6:
                C4832iT1 c4832iT1 = (C4832iT1) c5776mF1.P;
                c4832iT1.b = null;
                c4832iT1.c = new C5832mT1();
                c4832iT1.e = 0;
                c4832iT1.g = false;
                M92 m92 = c4832iT1.h;
                C5582lT1 c5582lT1 = new C5582lT1();
                m92.getClass();
                m92.j(null, c5582lT1);
                return C0589Fq2.a;
            case 7:
                return c5776mF1.P;
            case 8:
                IW1 iw1 = (IW1) c5776mF1.P;
                Context context = iw1.a;
                try {
                    try {
                        return EncryptedSharedPreferences.create(context, "maya_secure", new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
                    } catch (Throwable unused) {
                        try {
                            Context context2 = iw1.a;
                            return EncryptedSharedPreferences.create(context2, "maya_secure", new MasterKey.Builder(context2).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
                        } catch (Exception unused2) {
                            return context.getSharedPreferences("maya_secure_plain", 0);
                        }
                    }
                } catch (Exception unused3) {
                    context.deleteSharedPreferences("maya_secure");
                    Context context22 = iw1.a;
                    return EncryptedSharedPreferences.create(context22, "maya_secure", new MasterKey.Builder(context22).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
                }
            case 9:
                C4350gY1 c4350gY1 = (C4350gY1) c5776mF1.P;
                if (((C5716m02) c4350gY1.c.getValue()).a == 9205357640488583168L) {
                    return null;
                }
                C3419cq1 c3419cq1 = c4350gY1.c;
                if (C5716m02.e(((C5716m02) c3419cq1.getValue()).a)) {
                    return null;
                }
                return c4350gY1.a.b(((C5716m02) c3419cq1.getValue()).a);
            case 10:
                AY1 ay1 = (AY1) c5776mF1.P;
                String d5 = ay1.d();
                WorkDatabase workDatabase = (WorkDatabase) ay1.a;
                workDatabase.a();
                workDatabase.b();
                return workDatabase.h().l0().g(d5);
            case 11:
                return Float.valueOf(((PW) c5776mF1.P).B(125));
            case 12:
                C3967f12 c3967f12 = (C3967f12) c5776mF1.P;
                if (!((Boolean) c3967f12.X.getValue()).booleanValue() && (interfaceC0439Ef0 = c3967f12.O) != null) {
                    interfaceC0439Ef0.a();
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                InterfaceC1974Sz0 interfaceC1974Sz0 = (ML) c5776mF1.P;
                if (!((C5004jA0) interfaceC1974Sz0).d0()) {
                    ((NL) interfaceC1974Sz0).h0(null);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                N32 n32 = N32.a;
                N32.e(new YE((A42) c5776mF1.P, cs3, i2));
                return C0589Fq2.a;
            case 15:
                break;
            case 16:
                return C3737e62.b.s(((C3236c62) c5776mF1.P).b);
            case TYPE_SINT32_VALUE:
                return new E62(((C3236c62) c5776mF1.P).b);
            case TYPE_SINT64_VALUE:
                return (String) c5776mF1.P;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C5271kE0 a = ((C1049Kb2) c5776mF1.P).a();
                UD0 ud0 = a.N;
                if (a.a0 != ud0.p().size()) {
                    Iterator it5 = a.S.entrySet().iterator();
                    while (it5.hasNext()) {
                        ((C3266cE0) ((Map.Entry) it5.next()).getValue()).d = true;
                    }
                    if (!ud0.k0.d) {
                        UD0.U(ud0, false, 7);
                    }
                }
                return C0589Fq2.a;
            case 20:
                ((TerminalReelActivity) c5776mF1.P).finish();
                return C0589Fq2.a;
            case 21:
                return Boolean.valueOf(((JF0) c5776mF1.P).b());
            case 22:
                C4391gi2 c4391gi2 = (C4391gi2) ((AbstractC5643li2) c5776mF1.P);
                return Float.valueOf(BU2.k(((float) c4391gi2.a) / ((float) c4391gi2.b), 0.0f, 1.0f));
            case 23:
                C2016Tj2 c2016Tj2 = (C2016Tj2) c5776mF1.P;
                c2016Tj2.q0 = null;
                AbstractC3102bZ2.c(c2016Tj2);
                KY2.g(c2016Tj2);
                AbstractC4044fK2.d(c2016Tj2);
                return Boolean.TRUE;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new BaseInputConnection(((C1500Ok2) c5776mF1.P).a, false);
            case 25:
                C0099Ay0 c0099Ay0 = (C0099Ay0) c5776mF1.P;
                return new C8454wy0(MX2.a(c0099Ay0.a, c0099Ay0.b));
            case 26:
                C6405ol2 c6405ol2 = (C6405ol2) c5776mF1.P;
                c6405ol2.l0 = null;
                AbstractC3102bZ2.c(c6405ol2);
                KY2.g(c6405ol2);
                AbstractC4044fK2.d(c6405ol2);
                return Boolean.TRUE;
            case 27:
                ((C6159nm2) c5776mF1.P).v0.l(Boolean.valueOf(!r0.u0));
                return C0589Fq2.a;
            case 28:
                Object systemService = ((C8162vn2) c5776mF1.P).a.getSystemService("sensor");
                if (systemService instanceof SensorManager) {
                    return (SensorManager) systemService;
                }
                return null;
            default:
                return Float.valueOf(BU2.k(((DZ) ((JZ) c5776mF1.P)).a, 0.0f, 1.0f));
        }
        while (true) {
            C7986v52 c7986v52 = (C7986v52) c5776mF1.P;
            synchronized (c7986v52.f) {
                try {
                    if (!c7986v52.c) {
                        try {
                            c7986v52.c = z;
                            try {
                                C2199Vd1 c2199Vd1 = c7986v52.f;
                                int i4 = c2199Vd1.P;
                                if (i4 > 0) {
                                    Object[] objArr2 = c2199Vd1.N;
                                    int i5 = i3;
                                    ?? r6 = z;
                                    while (true) {
                                        C7736u52 c7736u52 = (C7736u52) objArr2[i5];
                                        C1056Kd1 c1056Kd1 = c7736u52.g;
                                        Object[] objArr3 = c1056Kd1.b;
                                        long[] jArr = c1056Kd1.a;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            int i6 = i3;
                                            while (true) {
                                                long j8 = jArr[i6];
                                                objArr = objArr2;
                                                if ((((~j8) << c) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i7 = 8;
                                                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                                                    for (int i9 = 0; i9 < i8; i9++) {
                                                        if ((j8 & 255) < 128) {
                                                            c7736u52.a.l(objArr3[(i6 << 3) + i9]);
                                                            i7 = 8;
                                                        }
                                                        j8 >>= i7;
                                                    }
                                                    i = 1;
                                                    i = 1;
                                                    if (i8 == i7) {
                                                    }
                                                } else {
                                                    i = 1;
                                                }
                                                if (i6 != length) {
                                                    i6 += i;
                                                    c = 7;
                                                    objArr2 = objArr;
                                                }
                                            }
                                        } else {
                                            objArr = objArr2;
                                            i = r6;
                                        }
                                        c1056Kd1.b();
                                        i5 += i;
                                        if (i5 >= i4) {
                                            r1 = 0;
                                        } else {
                                            c = 7;
                                            objArr2 = objArr;
                                            i3 = 0;
                                            r6 = true;
                                        }
                                    }
                                } else {
                                    r1 = i3;
                                }
                                c7986v52.c = r1;
                            } catch (Throwable th7) {
                                c7986v52.c = false;
                                throw th7;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            throw th;
                        }
                    }
                    c5776mF1 = this;
                    if (!C7986v52.a((C7986v52) c5776mF1.P)) {
                        return C0589Fq2.a;
                    }
                    c = 7;
                    i3 = 0;
                    z = true;
                } catch (Throwable th9) {
                    th = th9;
                }
            }
        }
    }
}
