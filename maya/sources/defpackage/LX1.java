package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class LX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Context R;
    public HashMap S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LX1(Context context, CS cs) {
        super(2, cs);
        this.V = context;
    }

    public static final String x(Context context, boolean z) {
        return AbstractC8320wQ2.h(context, z ? R.string.settings_core_search_on : R.string.settings_core_search_off, new Object[0]);
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LX1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        LX1 lx1 = new LX1(this.V, cs);
        lx1.U = obj;
        return lx1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(1:(1:(1:(4:6|7|8|10)(2:14|15))(23:16|17|18|19|(3:20|21|(2:23|(2:25|26)(1:63))(2:64|65))|27|(1:29)|30|(1:32)(2:59|(1:61)(1:62))|33|35|36|37|38|(1:40)(1:55)|41|43|44|45|46|(1:48)|49|50))(1:67))(2:89|(1:91)(1:92))|68|(4:71|(3:76|77|78)|79|69)|82|83|(1:85)(21:86|19|(4:20|21|(0)(0)|63)|27|(0)|30|(0)(0)|33|35|36|37|38|(0)(0)|41|43|44|45|46|(0)|49|50)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0141, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e5 A[Catch: all -> 0x0142, TRY_ENTER, TryCatch #2 {all -> 0x0142, blocks: (B:18:0x002a, B:19:0x00b6, B:20:0x00dd, B:23:0x00e5, B:27:0x00f6, B:29:0x00fa, B:30:0x0101, B:33:0x0120, B:59:0x0111), top: B:17:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fa A[Catch: all -> 0x0142, TryCatch #2 {all -> 0x0142, blocks: (B:18:0x002a, B:19:0x00b6, B:20:0x00dd, B:23:0x00e5, B:27:0x00f6, B:29:0x00fa, B:30:0x0101, B:33:0x0120, B:59:0x0111), top: B:17:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0111 A[Catch: all -> 0x0142, TryCatch #2 {all -> 0x0142, blocks: (B:18:0x002a, B:19:0x00b6, B:20:0x00dd, B:23:0x00e5, B:27:0x00f6, B:29:0x00fa, B:30:0x0101, B:33:0x0120, B:59:0x0111), top: B:17:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f5 A[SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        HashMap hashMap;
        Context context;
        Context context2;
        Boolean bool;
        C2646Zl0 c2646Zl0;
        KX1 kx1;
        V41 v41;
        Iterator it;
        boolean hasNext;
        String str;
        Object obj2;
        C1727Qp1 c1727Qp1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            Context applicationContext = this.V.getApplicationContext();
            hashMap = new HashMap();
            AS as = FX1.a;
            this.U = interfaceC7329sT;
            this.R = applicationContext;
            this.S = hashMap;
            this.T = 1;
            Object h = KX2.h(AbstractC7349sY.b, new CX1(applicationContext, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            context = applicationContext;
            obj = h;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    HashMap hashMap2 = (HashMap) this.U;
                    try {
                        LX2.c(obj);
                        return hashMap2;
                    } catch (Throwable unused) {
                        return hashMap2;
                    }
                }
                hashMap = this.S;
                context2 = this.R;
                try {
                    LX2.c(obj);
                    v41 = (V41) obj;
                    UU1 uu1 = IW1.g;
                    String str2 = v41.b0;
                    uu1.getClass();
                    hashMap.put("maya.language", UU1.g(str2).b);
                    hashMap.put("maya.memory_auto", x(context2, v41.v));
                    it = UU1.e().iterator();
                    while (true) {
                        hasNext = it.hasNext();
                        str = v41.n;
                        if (hasNext) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (TX2.b(((C1727Qp1) obj2).N, str)) {
                            break;
                        }
                    }
                    c1727Qp1 = (C1727Qp1) obj2;
                    if (c1727Qp1 != null) {
                        hashMap.put("maya.persona", c1727Qp1.O);
                    }
                    String str3 = v41.g0;
                    hashMap.put("typing.speed", AbstractC8320wQ2.h(context2, !TX2.b(str3, "slow") ? R.string.settings_core_adv_typing_slow : TX2.b(str3, "fast") ? R.string.settings_core_adv_typing_fast : R.string.settings_core_adv_typing_normal, new Object[0]));
                    EnumC0392Dt1.O.getClass();
                    EnumC0392Dt1 j = C0555Fi0.j(str);
                    IW1.g.getClass();
                    hashMap.put("voice_engine.voice", UU1.j(v41, j));
                } catch (Throwable unused2) {
                }
                try {
                    C1825Ro c = AbstractC4088fV2.c(context2);
                    hashMap.put("battery.saver", x(context2, c.a));
                    hashMap.put("battery.wake", x(context2, c.b));
                } catch (Throwable unused3) {
                }
                try {
                    hashMap.put("voice_engine.mode", AbstractC8320wQ2.h(context2, !OR2.e(context2).a ? R.string.settings_voice_engine_agentic : R.string.settings_voice_engine_normal, new Object[0]));
                } catch (Throwable unused4) {
                }
                try {
                    hashMap.put("maya.driving", x(context2, C6719q10.c.D(context2).a()));
                } catch (Throwable unused5) {
                }
                try {
                    RV rv = AbstractC7349sY.a;
                    c2646Zl0 = AbstractC5315kP0.a;
                    kx1 = new KX1(hashMap, context2, null);
                    this.U = hashMap;
                    this.R = null;
                    this.S = null;
                    this.T = 3;
                    if (KX2.h(c2646Zl0, kx1, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } catch (Throwable unused6) {
                }
                return hashMap;
            }
            hashMap = this.S;
            context = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            LX2.c(obj);
        }
        Map map = (Map) obj;
        for (AU1 au1 : (List) GU1.a.getValue()) {
            EnumC4949ix0 enumC4949ix0 = au1.m;
            if (enumC4949ix0 != null && (bool = (Boolean) map.get(enumC4949ix0)) != null) {
                hashMap.put(au1.a, x(context, bool.booleanValue()));
            }
        }
        IW1 d = IW1.g.d(context);
        this.U = interfaceC7329sT;
        this.R = context;
        this.S = hashMap;
        this.T = 2;
        obj = AbstractC7070rQ2.i(d.f, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        context2 = context;
        v41 = (V41) obj;
        UU1 uu12 = IW1.g;
        String str22 = v41.b0;
        uu12.getClass();
        hashMap.put("maya.language", UU1.g(str22).b);
        hashMap.put("maya.memory_auto", x(context2, v41.v));
        it = UU1.e().iterator();
        while (true) {
            hasNext = it.hasNext();
            str = v41.n;
            if (hasNext) {
            }
        }
        c1727Qp1 = (C1727Qp1) obj2;
        if (c1727Qp1 != null) {
        }
        String str32 = v41.g0;
        hashMap.put("typing.speed", AbstractC8320wQ2.h(context2, !TX2.b(str32, "slow") ? R.string.settings_core_adv_typing_slow : TX2.b(str32, "fast") ? R.string.settings_core_adv_typing_fast : R.string.settings_core_adv_typing_normal, new Object[0]));
        EnumC0392Dt1.O.getClass();
        EnumC0392Dt1 j2 = C0555Fi0.j(str);
        IW1.g.getClass();
        hashMap.put("voice_engine.voice", UU1.j(v41, j2));
        C1825Ro c2 = AbstractC4088fV2.c(context2);
        hashMap.put("battery.saver", x(context2, c2.a));
        hashMap.put("battery.wake", x(context2, c2.b));
        hashMap.put("voice_engine.mode", AbstractC8320wQ2.h(context2, !OR2.e(context2).a ? R.string.settings_voice_engine_agentic : R.string.settings_voice_engine_normal, new Object[0]));
        hashMap.put("maya.driving", x(context2, C6719q10.c.D(context2).a()));
        RV rv2 = AbstractC7349sY.a;
        c2646Zl0 = AbstractC5315kP0.a;
        kx1 = new KX1(hashMap, context2, null);
        this.U = hashMap;
        this.R = null;
        this.S = null;
        this.T = 3;
        if (KX2.h(c2646Zl0, kx1, this) == enumC7579tT) {
        }
        return hashMap;
    }
}
