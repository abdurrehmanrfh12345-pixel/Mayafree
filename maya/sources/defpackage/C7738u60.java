package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: u60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7738u60 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7738u60(int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, IW1 iw1) {
        super(0);
        this.O = 1;
        this.P = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.Q = i;
        this.S = iw1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        List q0;
        switch (this.O) {
            case 0:
                View rootView = ((View) this.R).getRootView();
                Rect rect = new Rect();
                rootView.getWindowVisibleDisplayFrame(rect);
                WF1 h = VU2.h(rect);
                GD0 gd0 = (GD0) ((InterfaceC1367Nd1) this.P).getValue();
                ((C2663Zp1) this.S).i(B60.c(this.Q, h, gd0 == null ? WF1.e : XU2.a(gd0.g(0L), OX2.c(gd0.V()))));
                return C0589Fq2.a;
            case 1:
                ((InterfaceC1367Nd1) this.P).setValue(null);
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
                List list = (List) interfaceC1367Nd1.getValue();
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        TK.s();
                        throw null;
                    }
                    if (i != this.Q) {
                        arrayList.add(obj);
                    }
                    i = i2;
                }
                AbstractC4590hV2.e((IW1) this.S, interfaceC1367Nd1, arrayList);
                return C0589Fq2.a;
            case 2:
                ((InterfaceC1367Nd1) this.P).setValue(Boolean.TRUE);
                KX2.d((InterfaceC7329sT) this.R, null, 0, new C7638th2((JF0) this.S, this.Q, null), 3);
                return C0589Fq2.a;
            default:
                C6164no c6164no = (C6164no) this.R;
                C1552Ox2 c1552Ox2 = (C1552Ox2) this.P;
                synchronized (c1552Ox2.K) {
                    q0 = SK.q0(c1552Ox2.K);
                }
                byte[] bArr = (byte[]) this.S;
                int i3 = this.Q;
                WY1 wy1 = c6164no.a;
                boolean z = true;
                if (wy1 != null && !c6164no.b) {
                    if (i3 != bArr.length) {
                        bArr = Arrays.copyOf(bArr, i3);
                    }
                    int i4 = 0;
                    for (byte[] bArr2 : SK.m0(6, SK.d0(Collections.singletonList(bArr), q0))) {
                        int i5 = 0;
                        while (true) {
                            if (i5 + 1 < bArr2.length) {
                                float[] fArr = c6164no.c;
                                if (i4 < fArr.length) {
                                    fArr[i4] = ((bArr2[r8] << 8) | (bArr2[i5] & 255)) / 32768.0f;
                                    i5 += 2;
                                    i4++;
                                }
                            }
                        }
                    }
                    int i6 = i4 / 512;
                    if (i6 != 0) {
                        try {
                            Arrays.fill(wy1.b, 0.0f);
                            Arrays.fill(wy1.c, 0.0f);
                            for (int i7 = 0; i7 < i6; i7++) {
                                c6164no.d[i7] = wy1.a(c6164no.c, i7 * 512);
                            }
                            Float V = SK.V(AbstractC6140ni.H(c6164no.d, i6));
                            c6164no.e = V != null ? V.floatValue() : 0.0f;
                            float[] fArr2 = c6164no.d;
                            int min = Math.min(i6, fArr2.length);
                            int i8 = 0;
                            for (int i9 = 0; i9 < min; i9++) {
                                if (fArr2[i9] >= 0.4f) {
                                    i8++;
                                }
                            }
                            if (i8 < 2) {
                                z = false;
                            }
                        } catch (Throwable unused) {
                            c6164no.b = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7738u60(View view, int i, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1) {
        super(0);
        this.O = 0;
        this.R = view;
        this.Q = i;
        this.P = interfaceC1367Nd1;
        this.S = c2663Zp1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7738u60(Object obj, Object obj2, Object obj3, int i, int i2) {
        super(0);
        this.O = i2;
        this.R = obj;
        this.P = obj2;
        this.S = obj3;
        this.Q = i;
    }
}
