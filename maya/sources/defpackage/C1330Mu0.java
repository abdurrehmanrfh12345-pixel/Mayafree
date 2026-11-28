package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Mu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1330Mu0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Context R;
    public AbstractC1019Ju0 S;
    public C2933au0 T;
    public C2574Yt0 U;
    public Iterator V;
    public C2262Vt0 W;
    public int X;
    public int Y;
    public int Z;
    public final /* synthetic */ Context a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1330Mu0(Context context, CS cs) {
        super(2, cs);
        this.a0 = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1330Mu0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1330Mu0(this.a0, cs);
    }

    /* JADX WARN: Path cross not found for [B:149:0x009b, B:161:0x00d6], limit reached: 220 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x032f A[Catch: all -> 0x0058, TryCatch #2 {all -> 0x0058, blocks: (B:14:0x043c, B:16:0x0347, B:18:0x034d, B:39:0x0453, B:40:0x045a, B:67:0x046a, B:68:0x0474, B:70:0x047a, B:72:0x0484, B:84:0x0049, B:86:0x02e3, B:88:0x02e9, B:90:0x0262, B:92:0x0268, B:94:0x0283, B:98:0x0302, B:100:0x0317, B:104:0x032f, B:105:0x02f0, B:107:0x02f6, B:118:0x0227, B:122:0x0237, B:124:0x023d, B:126:0x0244, B:127:0x0249), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02f0 A[Catch: all -> 0x0058, TryCatch #2 {all -> 0x0058, blocks: (B:14:0x043c, B:16:0x0347, B:18:0x034d, B:39:0x0453, B:40:0x045a, B:67:0x046a, B:68:0x0474, B:70:0x047a, B:72:0x0484, B:84:0x0049, B:86:0x02e3, B:88:0x02e9, B:90:0x0262, B:92:0x0268, B:94:0x0283, B:98:0x0302, B:100:0x0317, B:104:0x032f, B:105:0x02f0, B:107:0x02f6, B:118:0x0227, B:122:0x0237, B:124:0x023d, B:126:0x0244, B:127:0x0249), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x03d8 A[Catch: all -> 0x002e, TryCatch #6 {all -> 0x002e, blocks: (B:8:0x0021, B:10:0x03d2, B:12:0x03d8, B:75:0x03e4, B:77:0x03ed), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x034d A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #2 {all -> 0x0058, blocks: (B:14:0x043c, B:16:0x0347, B:18:0x034d, B:39:0x0453, B:40:0x045a, B:67:0x046a, B:68:0x0474, B:70:0x047a, B:72:0x0484, B:84:0x0049, B:86:0x02e3, B:88:0x02e9, B:90:0x0262, B:92:0x0268, B:94:0x0283, B:98:0x0302, B:100:0x0317, B:104:0x032f, B:105:0x02f0, B:107:0x02f6, B:118:0x0227, B:122:0x0237, B:124:0x023d, B:126:0x0244, B:127:0x0249), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x047a A[Catch: all -> 0x0058, LOOP:1: B:68:0x0474->B:70:0x047a, LOOP_END, TryCatch #2 {all -> 0x0058, blocks: (B:14:0x043c, B:16:0x0347, B:18:0x034d, B:39:0x0453, B:40:0x045a, B:67:0x046a, B:68:0x0474, B:70:0x047a, B:72:0x0484, B:84:0x0049, B:86:0x02e3, B:88:0x02e9, B:90:0x0262, B:92:0x0268, B:94:0x0283, B:98:0x0302, B:100:0x0317, B:104:0x032f, B:105:0x02f0, B:107:0x02f6, B:118:0x0227, B:122:0x0237, B:124:0x023d, B:126:0x0244, B:127:0x0249), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03e4 A[Catch: all -> 0x002e, TryCatch #6 {all -> 0x002e, blocks: (B:8:0x0021, B:10:0x03d2, B:12:0x03d8, B:75:0x03e4, B:77:0x03ed), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02e9 A[Catch: all -> 0x0058, TryCatch #2 {all -> 0x0058, blocks: (B:14:0x043c, B:16:0x0347, B:18:0x034d, B:39:0x0453, B:40:0x045a, B:67:0x046a, B:68:0x0474, B:70:0x047a, B:72:0x0484, B:84:0x0049, B:86:0x02e3, B:88:0x02e9, B:90:0x0262, B:92:0x0268, B:94:0x0283, B:98:0x0302, B:100:0x0317, B:104:0x032f, B:105:0x02f0, B:107:0x02f6, B:118:0x0227, B:122:0x0237, B:124:0x023d, B:126:0x0244, B:127:0x0249), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0268 A[Catch: all -> 0x0058, TryCatch #2 {all -> 0x0058, blocks: (B:14:0x043c, B:16:0x0347, B:18:0x034d, B:39:0x0453, B:40:0x045a, B:67:0x046a, B:68:0x0474, B:70:0x047a, B:72:0x0484, B:84:0x0049, B:86:0x02e3, B:88:0x02e9, B:90:0x0262, B:92:0x0268, B:94:0x0283, B:98:0x0302, B:100:0x0317, B:104:0x032f, B:105:0x02f0, B:107:0x02f6, B:118:0x0227, B:122:0x0237, B:124:0x023d, B:126:0x0244, B:127:0x0249), top: B:2:0x000b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x03c8 -> B:10:0x03d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x02d7 -> B:82:0x02e3). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        Object c5288kI1;
        Object c5788mI1;
        AbstractC1019Ju0 abstractC1019Ju0;
        C2574Yt0 c2574Yt0;
        Context context;
        AbstractC1019Ju0 abstractC1019Ju02;
        C2933au0 c2933au0;
        Iterator it;
        int i;
        int i2;
        EnumC7579tT enumC7579tT;
        AbstractC1019Ju0 abstractC1019Ju03;
        C2574Yt0 c2574Yt02;
        C2933au0 c2933au02;
        int i3;
        Iterator it2;
        int i4;
        Iterator it3;
        C2262Vt0 c2262Vt0;
        C2262Vt0 c2262Vt02;
        EnumC7579tT enumC7579tT2;
        Context context2;
        AbstractC1019Ju0 abstractC1019Ju04;
        C2933au0 c2933au03;
        Iterator it4;
        AbstractC1019Ju0 abstractC1019Ju05;
        C8938yu0 c8938yu0;
        C1330Mu0 c1330Mu0 = this;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        int i5 = c1330Mu0.Z;
        C8938yu0 c8938yu02 = C8938yu0.a;
        try {
            if (i5 == 0) {
                LX2.c(obj);
                Context applicationContext = c1330Mu0.a0.getApplicationContext();
                C5744m71 c5744m71 = C2586Yw0.a;
                String g = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
                if (g.length() == 0) {
                    c5288kI1 = new C5288kI1("no_relay");
                } else {
                    Context context3 = MayaApplication.N;
                    Context context4 = MayaApplication.N;
                    if (context4 == null) {
                        c5288kI1 = new C5288kI1("no_context");
                    } else {
                        AbstractC9098zX2 n = C2586Yw0.n(context4, g, "/v1/image/list", null, C2586Yw0.c());
                        if (n instanceof C1650Pw0) {
                            AbstractC7348sX2 i6 = C2586Yw0.i(((C1650Pw0) n).b);
                            if (i6 instanceof C0819Hw0) {
                                c5788mI1 = new C5538lI1(((C0819Hw0) i6).a, 0);
                            } else if (i6.equals(C0715Gw0.a)) {
                                c5288kI1 = new C5288kI1("no_lease");
                            } else {
                                if (!(i6 instanceof C0923Iw0)) {
                                    throw new RuntimeException();
                                }
                                c5788mI1 = new C5788mI1(((C0923Iw0) i6).a, 0);
                            }
                            c5288kI1 = c5788mI1;
                        } else if (n instanceof C1546Ow0) {
                            c5788mI1 = new C5788mI1(((C1546Ow0) n).b, 0);
                            c5288kI1 = c5788mI1;
                        } else {
                            if (!(n instanceof C1442Nw0)) {
                                throw new RuntimeException();
                            }
                            List list = DI1.a;
                            C1442Nw0 c1442Nw0 = (C1442Nw0) n;
                            int i7 = c1442Nw0.b;
                            try {
                                rk1 = new JSONObject(new String(c1442Nw0.c, GC.a));
                            } catch (Throwable th) {
                                rk1 = new RK1(th);
                            }
                            if (rk1 instanceof RK1) {
                                rk1 = null;
                            }
                            JSONObject jSONObject = (JSONObject) rk1;
                            if (200 > i7 || i7 >= 300 || jSONObject == null) {
                                String optString = jSONObject != null ? jSONObject.optString("error") : null;
                                if (optString == null) {
                                    optString = "";
                                }
                                String obj2 = AbstractC1564Pa2.s0(optString).toString();
                                c5288kI1 = TX2.b(obj2, "not_found") ? new C5288kI1("no_route") : TX2.b(obj2, "") ? new C5788mI1(AbstractC4244g8.j("http ", i7), i7) : new C5538lI1(AbstractC1564Pa2.p0(40, obj2), i7);
                            } else {
                                JSONArray optJSONArray = jSONObject.optJSONArray("images");
                                if (optJSONArray == null) {
                                    c5288kI1 = new C5037jI1(H30.N);
                                } else {
                                    ArrayList arrayList = new ArrayList(optJSONArray.length());
                                    HashSet hashSet = new HashSet();
                                    int length = optJSONArray.length();
                                    for (int i8 = 0; i8 < length; i8++) {
                                        JSONObject optJSONObject = optJSONArray.optJSONObject(i8);
                                        if (optJSONObject != null) {
                                            String k = AbstractC8195vw.k("id", optJSONObject);
                                            if (DI1.b.e(k) && hashSet.add(k)) {
                                                String k2 = AbstractC8195vw.k("request_id", optJSONObject);
                                                long f = DI1.f(optJSONObject.opt("created_at"));
                                                long f2 = DI1.f(optJSONObject.opt("expires_at"));
                                                String optString2 = optJSONObject.optString("aspect");
                                                String optString3 = optJSONObject.optString("mime");
                                                if (AbstractC2396Xa2.p(optString3)) {
                                                    optString3 = "image/jpeg";
                                                }
                                                arrayList.add(new CI1(f, f2, k, k2, optString2, optString3, AbstractC1564Pa2.p0(200, optJSONObject.optString("prompt"))));
                                            }
                                        }
                                    }
                                    c5288kI1 = new C5037jI1(arrayList);
                                }
                            }
                        }
                    }
                }
                C1538Ou0 c1538Ou0 = C1538Ou0.a;
                if (c5288kI1 instanceof C5037jI1) {
                    abstractC1019Ju0 = new C0499Eu0(((C5037jI1) c5288kI1).a);
                } else if (c5288kI1 instanceof C5288kI1) {
                    abstractC1019Ju0 = TX2.b(((C5288kI1) c5288kI1).a, "no_lease") ? C0603Fu0.a : C0707Gu0.a;
                } else if (c5288kI1 instanceof C5788mI1) {
                    abstractC1019Ju0 = C0915Iu0.a;
                } else {
                    if (!(c5288kI1 instanceof C5538lI1)) {
                        throw new RuntimeException();
                    }
                    abstractC1019Ju0 = C0811Hu0.a;
                }
                AtomicBoolean atomicBoolean = C1538Ou0.c;
                if (!atomicBoolean.compareAndSet(false, true)) {
                    return abstractC1019Ju0;
                }
                C2933au0 i9 = AbstractC3184bu0.i(applicationContext);
                if (i9.b.isEmpty()) {
                    atomicBoolean.set(false);
                    return abstractC1019Ju0;
                }
                List list2 = i9.b;
                C0499Eu0 c0499Eu0 = abstractC1019Ju0 instanceof C0499Eu0 ? (C0499Eu0) abstractC1019Ju0 : null;
                C2574Yt0 h = AbstractC3184bu0.h(list2, c0499Eu0 != null ? c0499Eu0.a : null, i9.c, AbstractC3184bu0.a, System.currentTimeMillis());
                c2574Yt0 = h;
                context = applicationContext;
                abstractC1019Ju02 = abstractC1019Ju0;
                c2933au0 = i9;
                it = h.a.iterator();
                i = 0;
                i2 = 0;
                if (!it.hasNext()) {
                }
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = c1330Mu0.Y;
                    int i10 = c1330Mu0.X;
                    C2262Vt0 c2262Vt03 = c1330Mu0.W;
                    Iterator it5 = c1330Mu0.V;
                    C2574Yt0 c2574Yt03 = c1330Mu0.U;
                    C2933au0 c2933au04 = c1330Mu0.T;
                    AbstractC1019Ju0 abstractC1019Ju06 = c1330Mu0.S;
                    Context context5 = c1330Mu0.R;
                    try {
                        LX2.c(obj);
                        i3 = i10;
                        EnumC7579tT enumC7579tT4 = enumC7579tT3;
                        C8938yu0 c8938yu03 = c8938yu02;
                        Object c = obj;
                        AbstractC0395Du0 abstractC0395Du0 = (AbstractC0395Du0) c;
                        if (abstractC0395Du0 instanceof C0187Bu0) {
                            c8938yu0 = c8938yu03;
                            if (TX2.b(abstractC0395Du0, c8938yu0)) {
                                ConcurrentHashMap.KeySetView keySetView = AbstractC3184bu0.a;
                                AbstractC3184bu0.b(context5, c2262Vt03.a);
                            }
                            it2 = it5;
                            c2574Yt02 = c2574Yt03;
                            abstractC1019Ju05 = abstractC1019Ju06;
                            context = context5;
                        } else {
                            i4++;
                            it2 = it5;
                            c2574Yt02 = c2574Yt03;
                            abstractC1019Ju05 = abstractC1019Ju06;
                            context = context5;
                            c8938yu0 = c8938yu03;
                        }
                        C2262Vt0 c2262Vt04 = c2262Vt03;
                        AbstractC3184bu0.a.remove(c2262Vt04.a);
                        c8938yu02 = c8938yu0;
                        enumC7579tT = enumC7579tT4;
                        abstractC1019Ju03 = abstractC1019Ju05;
                        c1330Mu0 = this;
                        c2933au02 = c2933au04;
                        while (it2.hasNext()) {
                            C2262Vt0 c2262Vt05 = (C2262Vt0) it2.next();
                            if (AbstractC3184bu0.a.add(c2262Vt05.a)) {
                                try {
                                    C5744m71 c5744m712 = C2586Yw0.a;
                                    AI1 f3 = C2586Yw0.f(c2262Vt05.b, c2262Vt05.c, c2262Vt05.a, false);
                                    if (f3 instanceof C8037vI1) {
                                        try {
                                            try {
                                                C1538Ou0 c1538Ou02 = C1538Ou0.a;
                                                byte[] bArr = ((C8037vI1) f3).a;
                                                C6216o02 b = C1538Ou0.b(c2262Vt05);
                                                String str = ((C8037vI1) f3).d;
                                                long j = ((C8037vI1) f3).e;
                                                enumC7579tT2 = enumC7579tT;
                                                String str2 = c2262Vt05.b;
                                                c8938yu03 = c8938yu02;
                                                String str3 = c2262Vt05.a;
                                                c1330Mu0.R = context;
                                                c1330Mu0.S = abstractC1019Ju03;
                                                c1330Mu0.T = c2933au02;
                                                c1330Mu0.U = c2574Yt02;
                                                c1330Mu0.V = it2;
                                                c1330Mu0.W = c2262Vt05;
                                                c1330Mu0.X = i3;
                                                c1330Mu0.Y = i4;
                                                C2574Yt0 c2574Yt04 = c2574Yt02;
                                                c1330Mu0.Z = 2;
                                                c = C1538Ou0.a.c(context, bArr, b, str, j, str2, str3, false, this);
                                                if (c == enumC7579tT4) {
                                                    return enumC7579tT4;
                                                }
                                                it5 = it4;
                                                c2933au04 = c2933au03;
                                                c2574Yt03 = c2574Yt04;
                                                abstractC1019Ju06 = abstractC1019Ju04;
                                                context5 = context2;
                                                c2262Vt03 = c2262Vt02;
                                                AbstractC0395Du0 abstractC0395Du02 = (AbstractC0395Du0) c;
                                                if (abstractC0395Du02 instanceof C0187Bu0) {
                                                }
                                                C2262Vt0 c2262Vt042 = c2262Vt03;
                                                AbstractC3184bu0.a.remove(c2262Vt042.a);
                                                c8938yu02 = c8938yu0;
                                                enumC7579tT = enumC7579tT4;
                                                abstractC1019Ju03 = abstractC1019Ju05;
                                                c1330Mu0 = this;
                                                c2933au02 = c2933au04;
                                                while (it2.hasNext()) {
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                c2262Vt03 = c2262Vt02;
                                                AbstractC3184bu0.a.remove(c2262Vt03.a);
                                                throw th;
                                            }
                                            context2 = context;
                                            c2262Vt02 = c2262Vt05;
                                            abstractC1019Ju04 = abstractC1019Ju03;
                                            c2933au03 = c2933au02;
                                            it4 = it2;
                                            enumC7579tT4 = enumC7579tT2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            c2262Vt02 = c2262Vt05;
                                        }
                                    } else {
                                        Context context6 = context;
                                        abstractC1019Ju05 = abstractC1019Ju03;
                                        enumC7579tT4 = enumC7579tT;
                                        Iterator it6 = it2;
                                        C2933au0 c2933au05 = c2933au02;
                                        c8938yu0 = c8938yu02;
                                        C2574Yt0 c2574Yt05 = c2574Yt02;
                                        try {
                                            if (f3 instanceof C9037zI1 ? true : f3 instanceof C7537tI1 ? true : f3.equals(C6538pI1.a)) {
                                                context = context6;
                                                c2262Vt042 = c2262Vt05;
                                                c2933au04 = c2933au05;
                                                c2574Yt02 = c2574Yt05;
                                                it2 = it6;
                                            } else {
                                                c2262Vt0 = c2262Vt05;
                                                try {
                                                    context = context6;
                                                    AbstractC3184bu0.b(context, c2262Vt0.a);
                                                    c2262Vt042 = c2262Vt0;
                                                    c2933au04 = c2933au05;
                                                    c2574Yt02 = c2574Yt05;
                                                    it2 = it6;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    c2262Vt03 = c2262Vt0;
                                                    AbstractC3184bu0.a.remove(c2262Vt03.a);
                                                    throw th;
                                                }
                                            }
                                            AbstractC3184bu0.a.remove(c2262Vt042.a);
                                            c8938yu02 = c8938yu0;
                                            enumC7579tT = enumC7579tT4;
                                            abstractC1019Ju03 = abstractC1019Ju05;
                                            c1330Mu0 = this;
                                            c2933au02 = c2933au04;
                                            while (it2.hasNext()) {
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            c2262Vt0 = c2262Vt05;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    c2262Vt0 = c2262Vt05;
                                }
                            } else {
                                c1330Mu0 = this;
                                c8938yu02 = c8938yu02;
                                c2933au02 = c2933au02;
                                it2 = it2;
                            }
                        }
                        AbstractC1019Ju0 abstractC1019Ju07 = abstractC1019Ju03;
                        C2933au0 c2933au06 = c2933au02;
                        C2574Yt0 c2574Yt06 = c2574Yt02;
                        it3 = c2574Yt06.c.iterator();
                        while (it3.hasNext()) {
                            AbstractC3184bu0.b(context, (String) it3.next());
                        }
                        File file = W5.a;
                        W5.c("IMAGE recovery list=" + abstractC1019Ju07.getClass().getSimpleName() + " fetched=" + i3 + " reasked=" + i4 + " dropped=" + c2574Yt06.c.size() + " waiting=" + c2933au06.b.size());
                        return abstractC1019Ju07;
                    } catch (Throwable th7) {
                        th = th7;
                        AbstractC3184bu0.a.remove(c2262Vt03.a);
                        throw th;
                    }
                }
                int i11 = c1330Mu0.Y;
                int i12 = c1330Mu0.X;
                C2262Vt0 c2262Vt06 = c1330Mu0.W;
                Iterator it7 = c1330Mu0.V;
                C2574Yt0 c2574Yt07 = c1330Mu0.U;
                C2933au0 c2933au07 = c1330Mu0.T;
                AbstractC1019Ju0 abstractC1019Ju08 = c1330Mu0.S;
                Context context7 = c1330Mu0.R;
                LX2.c(obj);
                c2574Yt0 = c2574Yt07;
                c2933au0 = c2933au07;
                abstractC1019Ju02 = abstractC1019Ju08;
                context = context7;
                EnumC7579tT enumC7579tT5 = enumC7579tT3;
                i = i11;
                i2 = i12;
                it = it7;
                Object c2 = obj;
                AbstractC0395Du0 abstractC0395Du03 = (AbstractC0395Du0) c2;
                if (abstractC0395Du03 instanceof C0187Bu0) {
                    if (TX2.b(abstractC0395Du03, c8938yu02)) {
                        ConcurrentHashMap.KeySetView keySetView2 = AbstractC3184bu0.a;
                        AbstractC3184bu0.b(context, c2262Vt06.a);
                    }
                    enumC7579tT3 = enumC7579tT5;
                    if (!it.hasNext()) {
                        C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
                        C2262Vt0 c2262Vt07 = (C2262Vt0) c1727Qp1.N;
                        CI1 ci1 = (CI1) c1727Qp1.O;
                        C5744m71 c5744m713 = C2586Yw0.a;
                        AbstractC7098rX2 g2 = C2586Yw0.g(ci1.a);
                        if (g2 instanceof C3784eI1) {
                            C1538Ou0 c1538Ou03 = C1538Ou0.a;
                            byte[] bArr2 = ((C3784eI1) g2).a;
                            C6216o02 b2 = C1538Ou0.b(c2262Vt07);
                            String str4 = ci1.a;
                            EnumC7579tT enumC7579tT6 = enumC7579tT3;
                            long j2 = ci1.d;
                            String str5 = c2262Vt07.b;
                            String str6 = c2262Vt07.a;
                            c1330Mu0.R = context;
                            c1330Mu0.S = abstractC1019Ju02;
                            c1330Mu0.T = c2933au0;
                            c1330Mu0.U = c2574Yt0;
                            c1330Mu0.V = it;
                            c1330Mu0.W = c2262Vt07;
                            c1330Mu0.X = i2;
                            c1330Mu0.Y = i;
                            c1330Mu0.Z = 1;
                            int i13 = i;
                            Context context8 = context;
                            int i14 = i2;
                            AbstractC1019Ju0 abstractC1019Ju09 = abstractC1019Ju02;
                            C2933au0 c2933au08 = c2933au0;
                            C2574Yt0 c2574Yt08 = c2574Yt0;
                            c2 = C1538Ou0.a.c(context, bArr2, b2, str4, j2, str5, str6, false, this);
                            enumC7579tT5 = enumC7579tT6;
                            if (c2 == enumC7579tT5) {
                                return enumC7579tT5;
                            }
                            abstractC1019Ju02 = abstractC1019Ju09;
                            c2574Yt0 = c2574Yt08;
                            c2933au0 = c2933au08;
                            i = i13;
                            i2 = i14;
                            c2262Vt06 = c2262Vt07;
                            context = context8;
                            AbstractC0395Du0 abstractC0395Du032 = (AbstractC0395Du0) c2;
                            if (abstractC0395Du032 instanceof C0187Bu0) {
                                i2++;
                                enumC7579tT3 = enumC7579tT5;
                                if (!it.hasNext()) {
                                    C2574Yt0 c2574Yt09 = c2574Yt0;
                                    enumC7579tT = enumC7579tT3;
                                    Iterator it8 = c2574Yt09.b.iterator();
                                    abstractC1019Ju03 = abstractC1019Ju02;
                                    c2574Yt02 = c2574Yt09;
                                    c2933au02 = c2933au0;
                                    i3 = i2;
                                    it2 = it8;
                                    i4 = i;
                                    while (it2.hasNext()) {
                                    }
                                    AbstractC1019Ju0 abstractC1019Ju072 = abstractC1019Ju03;
                                    C2933au0 c2933au062 = c2933au02;
                                    C2574Yt0 c2574Yt062 = c2574Yt02;
                                    it3 = c2574Yt062.c.iterator();
                                    while (it3.hasNext()) {
                                    }
                                    File file2 = W5.a;
                                    W5.c("IMAGE recovery list=" + abstractC1019Ju072.getClass().getSimpleName() + " fetched=" + i3 + " reasked=" + i4 + " dropped=" + c2574Yt062.c.size() + " waiting=" + c2933au062.b.size());
                                    return abstractC1019Ju072;
                                }
                            }
                        } else {
                            int i15 = i;
                            Context context9 = context;
                            int i16 = i2;
                            AbstractC1019Ju0 abstractC1019Ju010 = abstractC1019Ju02;
                            C2574Yt0 c2574Yt010 = c2574Yt0;
                            enumC7579tT5 = enumC7579tT3;
                            C2933au0 c2933au09 = c2933au0;
                            if (g2.equals(C4035fI1.a)) {
                                ConcurrentHashMap.KeySetView keySetView3 = AbstractC3184bu0.a;
                                context = context9;
                                AbstractC3184bu0.b(context, c2262Vt07.a);
                                abstractC1019Ju02 = abstractC1019Ju010;
                                c2574Yt0 = c2574Yt010;
                                c2933au0 = c2933au09;
                                i = i15;
                                i2 = i16;
                            } else {
                                context = context9;
                                abstractC1019Ju02 = abstractC1019Ju010;
                                c2574Yt0 = c2574Yt010;
                                c2933au0 = c2933au09;
                                i = i15;
                                i2 = i16;
                            }
                            enumC7579tT3 = enumC7579tT5;
                            if (!it.hasNext()) {
                            }
                        }
                    }
                }
            }
        } finally {
            C1538Ou0.c.set(false);
        }
    }
}
