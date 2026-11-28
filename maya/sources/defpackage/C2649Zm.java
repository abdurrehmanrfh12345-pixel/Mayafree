package defpackage;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: Zm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2649Zm extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ C2663Zp1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2649Zm(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = interfaceC1367Nd1;
        this.T = c2663Zp1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2649Zm) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2649Zm(this.R, this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object, SG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        File file;
        int i;
        int i2;
        File file2;
        BufferedWriter bufferedWriter;
        Object rk1;
        ArrayList arrayList;
        String str;
        C1363Nc1 c1363Nc1;
        C1219Ls1 c1219Ls1;
        LX2.c(obj);
        RT1 rt1 = ST1.Companion;
        String str2 = (String) this.S.getValue();
        rt1.getClass();
        C0948Jc1 c0948Jc1 = new C0948Jc1(RT1.a(str2), this.T.h(), ((Boolean) this.U.getValue()).booleanValue(), ((Boolean) this.V.getValue()).booleanValue(), false, false, false, 192);
        Context context = this.R;
        String str3 = null;
        String str4 = "msa_corpus";
        File file3 = new File(context.getExternalFilesDir(null), "msa_corpus");
        file3.mkdirs();
        File[] listFiles = file3.listFiles(new C8293wK(2));
        List F = listFiles != null ? AbstractC6140ni.F(listFiles, new C6108na(29)) : H30.N;
        if (F.isEmpty()) {
            File file4 = new File(context.getExternalFilesDir(null), "msa_corpus");
            file4.mkdirs();
            return new C8829yT(0, 0, 0, 0, 0, null, AbstractC5894mj.s("No .wav files in ", file4.getAbsolutePath()));
        }
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (Object obj2 : F) {
            int i6 = i4 + 1;
            if (i4 < 0) {
                TK.s();
                throw null;
            }
            File file5 = (File) obj2;
            F.size();
            file5.getName();
            try {
                rk1 = q13.n(AbstractC1250Ma0.i(file5));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = str3;
            }
            short[] sArr = (short[]) rk1;
            if (sArr == null || sArr.length == 0) {
                arrayList = arrayList2;
                str = str4;
                file5.getName();
            } else {
                C1219Ls1 c1219Ls12 = new C1219Ls1(0);
                ?? obj3 = new Object();
                C1363Nc1 c1363Nc12 = r7;
                arrayList = arrayList2;
                str = str4;
                C1363Nc1 c1363Nc13 = new C1363Nc1(context, c0948Jc1, C6060nO.l0, C3309cP.c0, C3309cP.d0, null, new A1(arrayList2, file5, (Object) obj3, 14), c1219Ls12, null, 544);
                try {
                    c1363Nc12.e();
                    byte[] bArr = new byte[3200];
                    int i7 = 0;
                    while (true) {
                        int length = sArr.length;
                        c1363Nc1 = c1363Nc12;
                        c1219Ls1 = c1363Nc1.h;
                        if (i7 >= length) {
                            break;
                        }
                        try {
                            int min = Math.min(1600, sArr.length - i7);
                            for (int i8 = 0; i8 < min; i8++) {
                                short s = sArr[i7 + i8];
                                int i9 = i8 * 2;
                                bArr[i9] = (byte) (s & 255);
                                bArr[i9 + 1] = (byte) ((s >> 8) & 255);
                            }
                            int i10 = min * 2;
                            c1219Ls1.f(i10, bArr);
                            C1060Ke1 c1060Ke1 = c1363Nc1.z;
                            if (c1060Ke1 != null) {
                                c1060Ke1.a(i10, bArr);
                            }
                            C1460Oa2 c1460Oa2 = c1363Nc1.A;
                            if (c1460Oa2 != null) {
                                c1460Oa2.c(i10, bArr);
                            }
                            i7 += min;
                            c1363Nc12 = c1363Nc1;
                        } catch (Throwable unused) {
                            try {
                                file5.getName();
                                i5 += obj3.N;
                                str4 = str;
                                i4 = i6;
                                arrayList2 = arrayList;
                                str3 = null;
                            } finally {
                                c1363Nc1.f();
                            }
                        }
                    }
                    byte[] bArr2 = new byte[32000];
                    c1219Ls1.f(32000, bArr2);
                    C1060Ke1 c1060Ke12 = c1363Nc1.z;
                    if (c1060Ke12 != null) {
                        c1060Ke12.a(32000, bArr2);
                    }
                    C1460Oa2 c1460Oa22 = c1363Nc1.A;
                    if (c1460Oa22 != null) {
                        c1460Oa22.c(32000, bArr2);
                    }
                } catch (Throwable unused2) {
                    c1363Nc1 = c1363Nc12;
                }
                i5 += obj3.N;
            }
            str4 = str;
            i4 = i6;
            arrayList2 = arrayList;
            str3 = null;
        }
        ArrayList arrayList3 = arrayList2;
        try {
            File file6 = new File(context.getExternalFilesDir(str3), str4);
            file6.mkdirs();
            file2 = new File(file6, "msa_results.csv");
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2), GC.a), 8192);
        } catch (Throwable unused3) {
            file = null;
        }
        try {
            bufferedWriter.append((CharSequence) "file,segment,duration_ms,action,p_direct,alpha,p_final,tau_high,engagement,regime,name_score,is_owner,hard_open,scorer,reason,label").append('\n');
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                C9079zT c9079zT = (C9079zT) it.next();
                C7337sV c7337sV = c9079zT.c;
                bufferedWriter.append((CharSequence) SK.R(TK.m(AbstractC4078fT0.a(c9079zT.a), String.valueOf(c9079zT.b), String.valueOf(c7337sV.l), c7337sV.d.name(), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.e)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.f)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.g)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.h)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.i)}, 1)), c7337sV.c, String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.k)}, 1)), String.valueOf(c7337sV.j), String.valueOf(c7337sV.m), c7337sV.o, AbstractC4078fT0.a(c7337sV.p), ""), ",", null, null, null, 62)).append('\n');
            }
            PZ2.s(bufferedWriter, null);
            arrayList3.size();
            file2.getAbsolutePath();
            file = file2;
            F.size();
            F.size();
            int size = F.size();
            if (arrayList3.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = arrayList3.iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    if (((C9079zT) it2.next()).c.d == EnumC6804qM1.FORWARD && (i11 = i11 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
                i = i11;
            }
            if (arrayList3.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it3 = arrayList3.iterator();
                int i12 = 0;
                while (it3.hasNext()) {
                    if (((C9079zT) it3.next()).c.d == EnumC6804qM1.ABSTAIN && (i12 = i12 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
                i2 = i12;
            }
            if (!arrayList3.isEmpty()) {
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    if (((C9079zT) it4.next()).c.d == EnumC6804qM1.SUPPRESS && (i3 = i3 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            return new C8829yT(size, i5, i, i2, i3, file, null);
        } finally {
        }
    }
}
