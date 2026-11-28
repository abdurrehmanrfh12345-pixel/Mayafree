package defpackage;

import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public Object S;
    public C1147La0 T;
    public String U;
    public int V;
    public int W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ MayaForegroundService Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LY0(MayaForegroundService mayaForegroundService, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.Z = mayaForegroundService;
        this.a0 = str;
        this.b0 = str2;
        this.c0 = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        LY0 ly0 = new LY0(this.Z, this.a0, this.b0, this.c0, cs);
        ly0.Y = obj;
        return ly0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:44|(10:48|49|50|51|52|53|(1:55)|56|57|58)|62|49|50|51|52|53|(0)|56|57|58) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010c, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0117  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0138 -> B:9:0x0188). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0173 -> B:8:0x017d). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object obj2;
        Object rk1;
        JSONArray optJSONArray;
        Object i;
        JSONObject jSONObject;
        String str;
        String str2;
        C1147La0 c1147La0;
        Object rk12;
        String str3;
        int length;
        int i2;
        JSONArray jSONArray;
        JSONObject jSONObject2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.X;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        int i4 = 2;
        MayaForegroundService mayaForegroundService = this.Z;
        try {
            if (i3 == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.Y;
                try {
                    rk1 = new JSONObject(this.c0);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                JSONObject jSONObject3 = (JSONObject) rk1;
                if (jSONObject3 == null || (optJSONArray = jSONObject3.optJSONArray("items")) == null || optJSONArray.length() == 0) {
                    return c0589Fq2;
                }
                IW1 d = IW1.g.d(mayaForegroundService.getApplicationContext());
                this.Y = interfaceC7329sT;
                this.R = jSONObject3;
                this.S = optJSONArray;
                this.X = 1;
                i = AbstractC7070rQ2.i(d.f, this);
                if (i == enumC7579tT) {
                    return enumC7579tT;
                }
                jSONObject = jSONObject3;
            } else if (i3 == 1) {
                JSONArray jSONArray2 = (JSONArray) this.S;
                JSONObject jSONObject4 = (JSONObject) this.R;
                LX2.c(obj);
                optJSONArray = jSONArray2;
                jSONObject = jSONObject4;
                i = obj;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                length = this.W;
                int i5 = this.V;
                String str4 = this.U;
                C1147La0 c1147La02 = this.T;
                str2 = (String) this.S;
                JSONArray jSONArray3 = (JSONArray) this.R;
                JSONObject jSONObject5 = (JSONObject) this.Y;
                LX2.c(obj);
                i2 = i5;
                JSONObject jSONObject6 = jSONObject5;
                str3 = str4;
                jSONObject2 = jSONObject6;
                JSONArray jSONArray4 = jSONArray3;
                c1147La0 = c1147La02;
                jSONArray = jSONArray4;
                i2++;
                i4 = 2;
                if (i2 >= length) {
                    try {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                        if (optJSONObject == null) {
                            i2++;
                            i4 = 2;
                            if (i2 >= length) {
                                M92 m92 = MayaForegroundService.P5;
                                Boolean bool = Boolean.FALSE;
                                m92.getClass();
                                m92.j(null, bool);
                                int optInt = jSONObject2.optInt("dropped", 0);
                                if (optInt > 0) {
                                    mayaForegroundService.F2(new QC(AbstractC5894mj.i("Baaki ", optInt, " file chhod di — ek baar me 5 tak hi sun paati hoon. Wo dobara share kar do."), true, false));
                                }
                                return c0589Fq2;
                            }
                        } else {
                            MayaForegroundService mayaForegroundService2 = this.Z;
                            String str5 = i2 == 0 ? this.a0 : "";
                            String str6 = this.b0;
                            this.Y = jSONObject2;
                            this.R = jSONArray;
                            this.S = str2;
                            this.T = c1147La0;
                            this.U = str3;
                            this.V = i2;
                            this.W = length;
                            this.X = i4;
                            JSONObject jSONObject7 = jSONObject2;
                            JSONArray jSONArray5 = jSONArray;
                            String str7 = str2;
                            C1147La0 c1147La03 = c1147La0;
                            String str8 = str3;
                            int i6 = i2;
                            if (MayaForegroundService.n0(mayaForegroundService2, optJSONObject, str5, str6, str3, c1147La03, str7, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c1147La02 = c1147La03;
                            jSONObject5 = jSONObject7;
                            jSONArray3 = jSONArray5;
                            str2 = str7;
                            str4 = str8;
                            i5 = i6;
                            i2 = i5;
                            JSONObject jSONObject62 = jSONObject5;
                            str3 = str4;
                            jSONObject2 = jSONObject62;
                            JSONArray jSONArray42 = jSONArray3;
                            c1147La0 = c1147La02;
                            jSONArray = jSONArray42;
                            i2++;
                            i4 = 2;
                            if (i2 >= length) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj2 = null;
                        M92 m922 = MayaForegroundService.P5;
                        Boolean bool2 = Boolean.FALSE;
                        m922.getClass();
                        m922.j(obj2, bool2);
                        throw th;
                    }
                }
            }
            V41 v41 = (V41) i;
            if (AbstractC2396Xa2.p(v41.a)) {
                QC qc = new QC("Gemini API key nahi hai 🥺 — Settings → Advanced me daal do, phir voice note sun ke matlab bata dungi.", true, false);
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                mayaForegroundService.F2(qc);
                return c0589Fq2;
            }
            IW1.g.getClass();
            C7266sD0 g = UU1.g(v41.b0);
            String str9 = g.a;
            int hashCode = str9.hashCode();
            if (hashCode == -1485061620) {
                if (str9.equals("hinglish")) {
                    str = "Hinglish — everyday spoken Hindi mixed with English, written in LATIN script only (never Devanagari)";
                    str2 = str;
                    c1147La0 = new C1147La0(v41.a);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
                    rk12 = C1310Mp0.C();
                    if (rk12 instanceof RK1) {
                    }
                    String str10 = (String) rk12;
                    M92 m923 = MayaForegroundService.P5;
                    Boolean bool3 = Boolean.TRUE;
                    m923.getClass();
                    m923.j(null, bool3);
                    str3 = str10;
                    length = optJSONArray.length();
                    i2 = 0;
                    JSONObject jSONObject8 = jSONObject;
                    jSONArray = optJSONArray;
                    jSONObject2 = jSONObject8;
                }
                str = g.d.concat(", written in its own native script");
                str2 = str;
                c1147La0 = new C1147La0(v41.a);
                InterfaceC0543Ff0 interfaceC0543Ff02 = MayaNotificationListener.N;
                rk12 = C1310Mp0.C();
                if (rk12 instanceof RK1) {
                }
                String str102 = (String) rk12;
                M92 m9232 = MayaForegroundService.P5;
                Boolean bool32 = Boolean.TRUE;
                m9232.getClass();
                m9232.j(null, bool32);
                str3 = str102;
                length = optJSONArray.length();
                i2 = 0;
                JSONObject jSONObject82 = jSONObject;
                jSONArray = optJSONArray;
                jSONObject2 = jSONObject82;
            } else if (hashCode != 3241) {
                if (hashCode == 3741 && str9.equals("ur")) {
                    str = "Urdu, written in the Urdu script (Perso-Arabic, Nastaliq), with Urdu vocabulary — never Devanagari";
                    str2 = str;
                    c1147La0 = new C1147La0(v41.a);
                    InterfaceC0543Ff0 interfaceC0543Ff022 = MayaNotificationListener.N;
                    rk12 = C1310Mp0.C();
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    String str1022 = (String) rk12;
                    M92 m92322 = MayaForegroundService.P5;
                    Boolean bool322 = Boolean.TRUE;
                    m92322.getClass();
                    m92322.j(null, bool322);
                    str3 = str1022;
                    length = optJSONArray.length();
                    i2 = 0;
                    JSONObject jSONObject822 = jSONObject;
                    jSONArray = optJSONArray;
                    jSONObject2 = jSONObject822;
                }
                str = g.d.concat(", written in its own native script");
                str2 = str;
                c1147La0 = new C1147La0(v41.a);
                InterfaceC0543Ff0 interfaceC0543Ff0222 = MayaNotificationListener.N;
                rk12 = C1310Mp0.C();
                if (rk12 instanceof RK1) {
                }
                String str10222 = (String) rk12;
                M92 m923222 = MayaForegroundService.P5;
                Boolean bool3222 = Boolean.TRUE;
                m923222.getClass();
                m923222.j(null, bool3222);
                str3 = str10222;
                length = optJSONArray.length();
                i2 = 0;
                JSONObject jSONObject8222 = jSONObject;
                jSONArray = optJSONArray;
                jSONObject2 = jSONObject8222;
            } else {
                if (str9.equals("en")) {
                    str = "English";
                    str2 = str;
                    c1147La0 = new C1147La0(v41.a);
                    InterfaceC0543Ff0 interfaceC0543Ff02222 = MayaNotificationListener.N;
                    rk12 = C1310Mp0.C();
                    if (rk12 instanceof RK1) {
                    }
                    String str102222 = (String) rk12;
                    M92 m9232222 = MayaForegroundService.P5;
                    Boolean bool32222 = Boolean.TRUE;
                    m9232222.getClass();
                    m9232222.j(null, bool32222);
                    str3 = str102222;
                    length = optJSONArray.length();
                    i2 = 0;
                    JSONObject jSONObject82222 = jSONObject;
                    jSONArray = optJSONArray;
                    jSONObject2 = jSONObject82222;
                }
                str = g.d.concat(", written in its own native script");
                str2 = str;
                c1147La0 = new C1147La0(v41.a);
                InterfaceC0543Ff0 interfaceC0543Ff022222 = MayaNotificationListener.N;
                rk12 = C1310Mp0.C();
                if (rk12 instanceof RK1) {
                }
                String str1022222 = (String) rk12;
                M92 m92322222 = MayaForegroundService.P5;
                Boolean bool322222 = Boolean.TRUE;
                m92322222.getClass();
                m92322222.j(null, bool322222);
                str3 = str1022222;
                length = optJSONArray.length();
                i2 = 0;
                JSONObject jSONObject822222 = jSONObject;
                jSONArray = optJSONArray;
                jSONObject2 = jSONObject822222;
            }
            if (i2 >= length) {
            }
        } catch (Throwable th3) {
            th = th3;
            obj2 = null;
        }
    }
}
