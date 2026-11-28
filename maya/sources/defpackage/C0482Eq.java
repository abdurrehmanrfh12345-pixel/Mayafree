package defpackage;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.Layout;

/* renamed from: Eq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0482Eq extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0482Eq(int i, long j, Object obj, Object obj2, Object obj3) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.P = j;
        this.R = obj2;
        this.S = obj3;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        float f;
        C3954ez c3954ez;
        float f2;
        C2124Uk2 c2124Uk2;
        boolean z;
        boolean z2;
        float a;
        float a2;
        switch (this.O) {
            case 0:
                WD0 wd0 = (WD0) obj;
                wd0.b();
                WF1 wf1 = (WF1) this.Q;
                float f3 = wf1.a;
                UG1 ug1 = (UG1) this.R;
                long j = this.P;
                AbstractC3043bL abstractC3043bL = (AbstractC3043bL) this.S;
                C3954ez c3954ez2 = wd0.N;
                CP cp = (CP) c3954ez2.O.O;
                float f4 = wf1.b;
                cp.F(f3, f4);
                try {
                    f2 = f3;
                    try {
                        InterfaceC2712a10.s(wd0, (C4109fb) ug1.N, 0L, j, 0L, 0L, 0.0f, abstractC3043bL, 0, 890);
                        ((CP) c3954ez2.O.O).F(-f2, -f4);
                        return C0589Fq2.a;
                    } catch (Throwable th) {
                        th = th;
                        f = f4;
                        c3954ez = c3954ez2;
                        ((CP) c3954ez.O.O).F(-f2, -f);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    f = f4;
                    c3954ez = c3954ez2;
                    f2 = f3;
                }
            case 1:
                if (((int) (r0.c >> 32)) < ((C2332Wk2) obj).b.d) {
                    float c = C7404sl2.c(((C6655pl2) this.Q).a.b);
                    C2559Yp1 c2559Yp1 = (C2559Yp1) this.R;
                    if (c2559Yp1.h() * c > C7404sl2.c(this.P)) {
                        c2559Yp1.i(c2559Yp1.h() * 0.9f);
                        return C0589Fq2.a;
                    }
                }
                ((InterfaceC1367Nd1) this.S).setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 2:
                C1935Sp1 c1935Sp1 = (C1935Sp1) obj;
                int i = c1935Sp1.b;
                long j2 = this.P;
                int e = i > C4904il2.e(j2) ? c1935Sp1.b : C4904il2.e(j2);
                int d = C4904il2.d(j2);
                int i2 = c1935Sp1.c;
                if (i2 >= d) {
                    i2 = C4904il2.d(j2);
                }
                long a3 = JO2.a(c1935Sp1.b(e), c1935Sp1.b(i2));
                SG1 sg1 = (SG1) this.R;
                int i3 = sg1.N;
                C0006Ab c0006Ab = c1935Sp1.a;
                c0006Ab.getClass();
                int e2 = C4904il2.e(a3);
                int d2 = C4904il2.d(a3);
                C2124Uk2 c2124Uk22 = c0006Ab.d;
                Layout layout = c2124Uk22.f;
                int length = layout.getText().length();
                if (e2 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0".toString());
                }
                if (e2 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length".toString());
                }
                if (d2 <= e2) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset".toString());
                }
                if (d2 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length".toString());
                }
                int i4 = (d2 - e2) * 4;
                float[] fArr = (float[]) this.Q;
                if (fArr.length - i3 < i4) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4".toString());
                }
                int lineForOffset = layout.getLineForOffset(e2);
                int lineForOffset2 = layout.getLineForOffset(d2 - 1);
                C0787Ho0 c0787Ho0 = new C0787Ho0(c2124Uk22);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int f5 = c2124Uk22.f(lineForOffset);
                        int max = Math.max(e2, lineStart);
                        int min = Math.min(d2, f5);
                        float g = c2124Uk22.g(lineForOffset);
                        float e3 = c2124Uk22.e(lineForOffset);
                        int i5 = i3;
                        int i6 = e2;
                        int i7 = d2;
                        boolean z3 = false;
                        boolean z4 = layout.getParagraphDirection(lineForOffset) == 1;
                        boolean z5 = !z4;
                        int i8 = max;
                        int i9 = i5;
                        while (i8 < min) {
                            boolean isRtlCharAt = layout.isRtlCharAt(i8);
                            if (!z4 || isRtlCharAt) {
                                c2124Uk2 = c2124Uk22;
                                if (z4 && isRtlCharAt) {
                                    float a4 = c0787Ho0.a(i8, false, false, false);
                                    z = z4;
                                    a = c0787Ho0.a(i8 + 1, true, true, false);
                                    z2 = false;
                                    a2 = a4;
                                } else {
                                    z = z4;
                                    if (z5 && isRtlCharAt) {
                                        float a5 = c0787Ho0.a(i8, false, false, true);
                                        a = c0787Ho0.a(i8 + 1, true, true, true);
                                        a2 = a5;
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                        a = c0787Ho0.a(i8, false, false, false);
                                        a2 = c0787Ho0.a(i8 + 1, true, true, false);
                                    }
                                }
                            } else {
                                c2124Uk2 = c2124Uk22;
                                a = c0787Ho0.a(i8, z3, z3, true);
                                a2 = c0787Ho0.a(i8 + 1, true, true, true);
                                z = z4;
                                z2 = false;
                            }
                            fArr[i9] = a;
                            fArr[i9 + 1] = g;
                            fArr[i9 + 2] = a2;
                            fArr[i9 + 3] = e3;
                            i9 += 4;
                            i8++;
                            z3 = z2;
                            c2124Uk22 = c2124Uk2;
                            z4 = z;
                        }
                        C2124Uk2 c2124Uk23 = c2124Uk22;
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            i3 = i9;
                            e2 = i6;
                            d2 = i7;
                            c2124Uk22 = c2124Uk23;
                        }
                    }
                }
                int c2 = (C4904il2.c(a3) * 4) + sg1.N;
                int i10 = sg1.N;
                while (true) {
                    RG1 rg1 = (RG1) this.S;
                    if (i10 >= c2) {
                        sg1.N = c2;
                        rg1.N = c0006Ab.b() + rg1.N;
                        return C0589Fq2.a;
                    }
                    int i11 = i10 + 1;
                    float f6 = fArr[i11];
                    float f7 = rg1.N;
                    fArr[i11] = f6 + f7;
                    int i12 = i10 + 3;
                    fArr[i12] = fArr[i12] + f7;
                    i10 += 4;
                }
            default:
                byte[] bArr = (byte[]) obj;
                TG1 tg1 = (TG1) this.Q;
                if (tg1.N < 0) {
                    tg1.N = SystemClock.elapsedRealtime() - this.P;
                }
                ((TG1) this.R).N += bArr.length;
                ((AudioTrack) this.S).write(bArr, 0, bArr.length);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0482Eq(long j, float[] fArr, SG1 sg1, RG1 rg1) {
        super(1);
        this.O = 2;
        this.P = j;
        this.Q = fArr;
        this.R = sg1;
        this.S = rg1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0482Eq(WF1 wf1, UG1 ug1, long j, C1725Qp c1725Qp) {
        super(1);
        this.O = 0;
        this.Q = wf1;
        this.R = ug1;
        this.P = j;
        this.S = c1725Qp;
    }
}
