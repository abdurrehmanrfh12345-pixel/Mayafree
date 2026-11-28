package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: n41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5982n41 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5982n41(int i, Object obj, Object obj2) {
        super(0);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        R72 r72;
        Object rk1;
        long g;
        int i = 0;
        switch (this.O) {
            case 0:
                if (((C6484p5) this.P) != null && ((W7) this.Q).f && (r72 = R72.s) != null) {
                    r72.b();
                }
                return C0589Fq2.a;
            case 1:
                C1543Ov1 c1543Ov1 = C1543Ov1.a;
                String f = C1543Ov1.f();
                String str = ((C3233c6) this.P).k;
                EnumC7174rq2[] values = EnumC7174rq2.values();
                int length = values.length;
                while (true) {
                    if (i < length) {
                        EnumC7174rq2 enumC7174rq2 = values[i];
                        if (TX2.b(enumC7174rq2.N, str)) {
                            r5 = enumC7174rq2;
                        } else {
                            i++;
                        }
                    }
                }
                EnumC7174rq2 enumC7174rq22 = r5 == null ? EnumC7174rq2.CUTE : r5;
                Set set = J20.a;
                U41 u41 = (U41) this.Q;
                C7266sD0 c7266sD0 = u41.M;
                return new C6925qq2(f, enumC7174rq22, J20.a(c7266sD0.a, c7266sD0.c), new C3979f41(u41, 16), P31.Y);
            case 2:
                File file = W5.a;
                YK1.d("MEMSEARCH fetch installed version=", ((C71) this.P).f((Context) this.Q));
                C7680ts0 c7680ts0 = C3494d81.c;
                if (c7680ts0 != null) {
                    c7680ts0.r();
                }
                return C0589Fq2.a;
            case 3:
                IY1 iy1 = (IY1) this.P;
                if (((Boolean) ((InterfaceC0543Ff0) iy1.c.d).l(JY1.P)).booleanValue()) {
                    KX2.d((InterfaceC7329sT) this.Q, null, 0, new C4864ib1(iy1, null), 3);
                }
                return Boolean.TRUE;
            case 4:
                DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
                ((InterfaceC1367Nd1) this.Q).setValue((AbstractC2054Tt0) this.P);
                return C0589Fq2.a;
            case 5:
                ((C5218k10) this.P).b.setValue((PW) this.Q);
                return C0589Fq2.a;
            case 6:
                float h = ((C2559Yp1) this.Q).h();
                return Float.valueOf(BU2.k((((C5218k10) this.P).a.s() - h) / (0.0f - h), 0.0f, 1.0f));
            case 7:
                return new C5218k10((EnumC5469l10) this.P, (InterfaceC0543Ff0) this.Q);
            case 8:
                try {
                    ((Context) this.P).startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((C5137jh1) this.Q).g)).addFlags(268435456));
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            case 9:
                AbstractC3599dY2.h((Context) this.P, ((C6158nm1) this.Q).b);
                return C0589Fq2.a;
            case 10:
                ((InterfaceC0543Ff0) this.P).l((C5908mm1) this.Q);
                return C0589Fq2.a;
            case 11:
                ((InterfaceC0543Ff0) this.P).l((EnumC0587Fq0) this.Q);
                return C0589Fq2.a;
            case 12:
                ((InterfaceC0543Ff0) this.P).l((EnumC0576Fn1) this.Q);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                ((InterfaceC0543Ff0) this.P).l((EnumC1719Qn1) this.Q);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                return WP2.a(((C1839Rr1) this.P).a, "POST", "/files/" + ((UG1) this.Q).N + "/complete", null, null, null, 28);
            case 15:
                return WP2.a(((C1839Rr1) this.P).a, "POST", "/files", ((JSONObject) this.Q).toString().getBytes(GC.a), "application/json", null, 16);
            case 16:
                Object obj = C0589Fq2.a;
                Context context = (Context) this.P;
                C6432os1 c6432os1 = (C6432os1) this.Q;
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    Uri parse = Uri.parse(c6432os1.n);
                    String str2 = c6432os1.e;
                    if (AbstractC2396Xa2.p(str2)) {
                        str2 = "*/*";
                    }
                    context.startActivity(intent.setDataAndType(parse, str2).addFlags(268435457));
                    rk1 = obj;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (!(!(rk1 instanceof RK1))) {
                    Toast.makeText(context, AbstractC8320wQ2.h(context, R.string.toolsui_pcwork_cant_open, new Object[0]), 0).show();
                }
                return obj;
            case TYPE_SINT32_VALUE:
                ((RG) this.P).v = true;
                ((InterfaceC0439Ef0) this.Q).a();
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                try {
                    ((Context) this.P).startActivity(new Intent("android.intent.action.VIEW").setDataAndType((Uri) this.Q, "image/*").addFlags(268435457));
                } catch (Throwable unused2) {
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C0204By1 c0204By1 = (C0204By1) this.P;
                C0308Cy1 c0308Cy1 = (C0308Cy1) c0204By1.d.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = c0308Cy1.d.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    C5756mA1 c5756mA1 = (C5756mA1) this.Q;
                    String str3 = c5756mA1.a;
                    if (!hasNext) {
                        ArrayList e0 = SK.e0(c5756mA1, arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : c0308Cy1.b) {
                            if (!TX2.b(((C4628hf0) obj2).a, str3)) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : c0308Cy1.c) {
                            if (!TX2.b(((C5879mf0) obj3).a, str3)) {
                                arrayList3.add(obj3);
                            }
                        }
                        c0204By1.M(C0308Cy1.a(c0308Cy1, null, arrayList2, arrayList3, e0, null, 17), false);
                        return C0589Fq2.a;
                    }
                    Object next = it.next();
                    if (!TX2.b(((C5756mA1) next).a, str3)) {
                        arrayList.add(next);
                    }
                }
            case 20:
                List list = C2954az1.a;
                JSONObject optJSONObject = ((C4199fx1) ((AbstractC4701hx1) this.P)).a.optJSONObject("room");
                r5 = optJSONObject != null ? C2954az1.q(optJSONObject) : null;
                if (r5 != null) {
                    ((C0204By1) this.Q).f(new C2179Uy1(r5));
                }
                return C0589Fq2.a;
            case 21:
                C0204By1 c0204By12 = (C0204By1) this.P;
                C0308Cy1 c0308Cy12 = (C0308Cy1) c0204By12.d.getValue();
                String str4 = ((C3956ez1) ((RS2) this.Q)).N;
                C5756mA1 c5756mA12 = c0308Cy12.a;
                if (c5756mA12 != null) {
                    c0308Cy12 = C0308Cy1.a(c0308Cy12, new C5756mA1(c5756mA12.a, str4), null, null, null, null, 30);
                }
                c0204By12.M(c0308Cy12, false);
                return C0589Fq2.a;
            case 22:
                return new File(((Context) this.P).getApplicationContext().getFilesDir(), "datastore/".concat(((C7009rB1) this.Q).a.concat(".preferences_pb")));
            case 23:
                C1056Kd1 c1056Kd1 = (C1056Kd1) this.P;
                Object[] objArr = c1056Kd1.b;
                long[] jArr = c1056Kd1.a;
                int length2 = jArr.length - 2;
                if (length2 >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length2)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    ((YO) this.Q).A(objArr[(i2 << 3) + i4]);
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                            }
                        }
                        if (i2 != length2) {
                            i2++;
                        }
                    }
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                WF1 wf1 = (WF1) this.P;
                if (wf1 != null) {
                    return wf1;
                }
                GD0 gd0 = (GD0) this.Q;
                if (!gd0.I()) {
                    gd0 = null;
                }
                if (gd0 != null) {
                    return XU2.a(0L, OX2.c(gd0.V()));
                }
                return null;
            case 25:
                long j2 = ((C0411Dy0) ((InterfaceC1367Nd1) this.Q).getValue()).a;
                C8827yS1 c8827yS1 = (C8827yS1) this.P;
                WR1 e = c8827yS1.e();
                long j3 = 9205357640488583168L;
                if (e != null) {
                    EnumC2230Vl0 c = c8827yS1.c();
                    int i5 = c == null ? -1 : AbstractC9077zS1.a[c.ordinal()];
                    if (i5 != -1) {
                        if (i5 == 1) {
                            g = AbstractC3312cP2.g(c8827yS1, j2, e.a);
                        } else {
                            if (i5 != 2) {
                                if (i5 != 3) {
                                    throw new RuntimeException();
                                }
                                throw new IllegalStateException("SelectionContainer does not support cursor".toString());
                            }
                            g = AbstractC3312cP2.g(c8827yS1, j2, e.b);
                        }
                        j3 = g;
                    }
                }
                return new C7891ui1(j3);
            case 26:
                ((InterfaceC0543Ff0) this.P).l((AU1) this.Q);
                return C0589Fq2.a;
            case 27:
                float f2 = AbstractC2842aX1.a;
                ((InterfaceC1367Nd1) this.P).setValue("");
                try {
                    ((C1466Oc0) this.Q).b();
                } catch (Throwable unused3) {
                }
                return C0589Fq2.a;
            case 28:
                ((InterfaceC1367Nd1) this.Q).setValue(Collections.singletonList((OX1) this.P));
                return C0589Fq2.a;
            default:
                ((InterfaceC1367Nd1) this.Q).setValue((List) this.P);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5982n41(C7797uL c7797uL, Context context, C5137jh1 c5137jh1) {
        super(0);
        this.O = 8;
        this.P = context;
        this.Q = c5137jh1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5982n41(InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(0);
        this.O = 7;
        this.P = EnumC5469l10.N;
        this.Q = interfaceC0543Ff0;
    }
}
