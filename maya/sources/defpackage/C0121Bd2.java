package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Bd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0121Bd2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0121Bd2(Object obj, int i) {
        super(1);
        this.O = i;
        this.P = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0122, code lost:
    
        if (r2.equals("arrow") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x012e, code lost:
    
        r10 = r5 + r16;
        defpackage.InterfaceC2712a10.v0(r0, r13, defpackage.HO2.a(r5 - r16, r15), defpackage.HO2.a(r10, r15), 4.0f, 0, null, 496);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x015a, code lost:
    
        if (defpackage.TX2.b(r12.a, "arrow") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x015c, code lost:
    
        r12 = r10 - (0.3f * r16);
        r16 = r16 * 0.25f;
        defpackage.InterfaceC2712a10.v0(r0, r13, defpackage.HO2.a(r10, r15), defpackage.HO2.a(r12, r15 - r16), 4.0f, 0, null, 496);
        defpackage.InterfaceC2712a10.v0(r0, r13, defpackage.HO2.a(r10, r15), defpackage.HO2.a(r12, r15 + r16), 4.0f, 0, null, 496);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x012b, code lost:
    
        if (r2.equals("line") == false) goto L25;
     */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        long j;
        switch (this.O) {
            case 0:
                Throwable th = (Throwable) obj;
                C0017Ad2 c0017Ad2 = (C0017Ad2) this.P;
                InterfaceC1761Qy interfaceC1761Qy = c0017Ad2.P;
                if (interfaceC1761Qy != null) {
                    interfaceC1761Qy.p(th);
                }
                c0017Ad2.P = null;
                return C0589Fq2.a;
            case 1:
                int intValue = ((Number) obj).intValue();
                C3134bh2 c3134bh2 = (C3134bh2) this.P;
                return AbstractC3637di0.k(c3134bh2.a, c3134bh2.i.e + intValue, "l", ":");
            case 2:
                return C0767Hj0.H((String) obj, ((C0349Di2) this.P).b);
            case 3:
                float[] fArr = ((C4329gT0) obj).a;
                GD0 gd0 = (GD0) this.P;
                if (gd0.I()) {
                    IY2.d(gd0).M(gd0, fArr);
                }
                return C0589Fq2.a;
            case 4:
                float floatValue = ((Number) obj).floatValue();
                C8400wk2 c8400wk2 = (C8400wk2) this.P;
                float h = c8400wk2.a.h() + floatValue;
                C2559Yp1 c2559Yp1 = c8400wk2.b;
                float h2 = c2559Yp1.h();
                C2559Yp1 c2559Yp12 = c8400wk2.a;
                if (h > h2) {
                    floatValue = c2559Yp1.h() - c2559Yp12.h();
                } else if (h < 0.0f) {
                    floatValue = -c2559Yp12.h();
                }
                c2559Yp12.i(c2559Yp12.h() + floatValue);
                return Float.valueOf(floatValue);
            case 5:
                String str = ((C6417oo2) obj).a;
                ((C7416so2) this.P).getClass();
                return C7416so2.u(str);
            case 6:
                return new O2((C6207ny2) this.P, 16);
            case 7:
                byte[] bArr = (byte[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.P;
                synchronized (byteArrayOutputStream) {
                    byteArrayOutputStream.write(bArr);
                }
                return C0589Fq2.a;
            case 8:
                C3507dB2 c3507dB2 = (C3507dB2) obj;
                String a = c3507dB2.a();
                if (AbstractC2396Xa2.p(a)) {
                    a = AbstractC1564Pa2.p0(40, c3507dB2.v);
                }
                String obj2 = AbstractC1564Pa2.s0(a.replace('\"', '\'').replace('\n', ' ')).toString();
                Set set = AbstractC3108bb0.a;
                String str2 = AbstractC3108bb0.a(c3507dB2, (BB2) this.P).a() ? " FINAL" : "";
                StringBuilder sb = new StringBuilder("#");
                AbstractC8195vw.t(c3507dB2.a, " \"", obj2, "\"", sb);
                sb.append(str2);
                return sb.toString();
            case 9:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                C2500Ya2 c2500Ya2 = new C2500Ya2(4.0f, 0.0f, 0, 0, null, 30);
                C1589Ph.a.a();
                long j2 = C1589Ph.c().l;
                float d = C5716m02.d(interfaceC2712a10.d());
                float b = C5716m02.b(interfaceC2712a10.d());
                float f = d / 2.0f;
                float f2 = b / 2.0f;
                float min = (Math.min(d, b) / 2.0f) * 0.8f;
                C6672pq c6672pq = (C6672pq) this.P;
                String str3 = c6672pq.a;
                switch (str3.hashCode()) {
                    case -1360216880:
                        j = j2;
                        if (str3.equals("circle")) {
                            InterfaceC2712a10.G(interfaceC2712a10, j, min, HO2.a(f, f2), c2500Ya2, 104);
                            break;
                        }
                        InterfaceC2712a10.b0(interfaceC2712a10, j, HO2.a(f - min, f2 - (0.7f * min)), KZ2.a(2 * min, 1.4f * min), 0.0f, c2500Ya2, 104);
                        break;
                    case 3321844:
                        break;
                    case 93090825:
                        break;
                    case 1497762312:
                        if (str3.equals("triangle")) {
                            C0526Fb a2 = TS2.a();
                            a2.i(f, f2 - min);
                            float f3 = f2 + min;
                            a2.h(f - min, f3);
                            a2.h(f + min, f3);
                            a2.e();
                            InterfaceC2712a10.O(interfaceC2712a10, a2, j2, c2500Ya2, 52);
                            break;
                        }
                        j = j2;
                        InterfaceC2712a10.b0(interfaceC2712a10, j, HO2.a(f - min, f2 - (0.7f * min)), KZ2.a(2 * min, 1.4f * min), 0.0f, c2500Ya2, 104);
                        break;
                    default:
                        j = j2;
                        InterfaceC2712a10.b0(interfaceC2712a10, j, HO2.a(f - min, f2 - (0.7f * min)), KZ2.a(2 * min, 1.4f * min), 0.0f, c2500Ya2, 104);
                        break;
                }
                return C0589Fq2.a;
            case 10:
                List list = (List) ((HashMap) this.P).get(Long.valueOf(((O71) obj).a));
                return list == null ? H30.N : list;
            case 11:
                return Boolean.valueOf(((O71) obj).a == ((O71) this.P).a);
            case 12:
                return Boolean.valueOf(((C4686ht2) ((C1727Qp1) obj).N).a == ((C4686ht2) this.P).a);
            default:
                JSONObject jSONObject = ((JSONArray) this.P).getJSONObject(((Number) obj).intValue());
                JSONObject optJSONObject = jSONObject.optJSONObject("statistics");
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                return AbstractC5894mj.n(AbstractC8195vw.o("• ", jSONObject.getJSONObject("snippet").optString("title"), " — ", optJSONObject.optString("viewCount", "0"), " views, "), optJSONObject.optString("likeCount", "0"), " likes, ", optJSONObject.optString("commentCount", "0"), " comments");
        }
    }
}
