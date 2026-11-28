package defpackage;

import java.io.File;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class C41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public F82 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ U41 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ JSONObject W;
    public final /* synthetic */ MT1 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C41(U41 u41, String str, JSONObject jSONObject, MT1 mt1, int i, boolean z, String str2, CS cs) {
        super(2, cs);
        this.U = u41;
        this.V = str;
        this.W = jSONObject;
        this.X = mt1;
        this.Y = i;
        this.Z = z;
        this.a0 = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C41) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C41 c41 = new C41(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, cs);
        c41.T = obj;
        return c41;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x010f, code lost:
    
        if (r15.s0() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0111, code lost:
    
        defpackage.NT1.c(r15, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01c4, code lost:
    
        if (r15.s0() == false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012f A[Catch: all -> 0x0136, TryCatch #3 {all -> 0x0136, blocks: (B:39:0x011d, B:41:0x012f, B:42:0x013a, B:44:0x0174, B:71:0x01cb), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0174 A[Catch: all -> 0x0136, TRY_LEAVE, TryCatch #3 {all -> 0x0136, blocks: (B:39:0x011d, B:41:0x012f, B:42:0x013a, B:44:0x0174, B:71:0x01cb), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    /* JADX WARN: Type inference failed for: r1v0, types: [tT, Sz0, java.lang.Object] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        F82 f82;
        MT1 mt1;
        ?? r1 = EnumC7579tT.N;
        int i = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.T;
                F82 d = KX2.d(interfaceC7329sT, null, 0, new B41(this.U, null), 3);
                try {
                    U41 u41 = this.U;
                    String str = this.V;
                    JSONObject jSONObject = this.W;
                    this.T = interfaceC7329sT;
                    this.R = d;
                    this.S = 1;
                    obj = u41.B(str, jSONObject, this);
                    if (obj == r1) {
                        return r1;
                    }
                    f82 = d;
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    f82 = d;
                    File file = W5.a;
                    String str2 = this.V;
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    if (message == null) {
                    }
                    W5.c("TOOL " + str2 + " crashed: " + simpleName + ": " + (message == null ? AbstractC1564Pa2.p0(160, message) : null));
                    U41 u412 = this.U;
                    String str3 = this.V;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(": app me internal error, tool chal nahi paaya");
                    u412.E0 = sb.toString();
                    if (!this.Z) {
                    }
                    f82.g(null);
                    this.U.B0.decrementAndGet();
                    mt1 = this.X;
                    if (mt1 != null) {
                    }
                    return C0589Fq2.a;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f82 = this.R;
                try {
                    LX2.c(obj);
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    File file2 = W5.a;
                    String str22 = this.V;
                    String simpleName2 = th.getClass().getSimpleName();
                    String message2 = th.getMessage();
                    W5.c("TOOL " + str22 + " crashed: " + simpleName2 + ": " + (message2 == null ? AbstractC1564Pa2.p0(160, message2) : null));
                    U41 u4122 = this.U;
                    String str32 = this.V;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str32);
                    sb2.append(": app me internal error, tool chal nahi paaya");
                    u4122.E0 = sb2.toString();
                    if (!this.Z) {
                        U41 u413 = this.U;
                        String str4 = this.a0;
                        String str5 = this.V;
                        try {
                            InterfaceC3945ew2 interfaceC3945ew2 = u413.W;
                            if (interfaceC3945ew2 == null) {
                                interfaceC3945ew2 = null;
                            }
                            Set set = AbstractC7016rD0.a;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", "Ye tool abhi chal nahi paaya (app me internal error). User ko seedha bolo ki ye kaam abhi nahi ho paya; dobara try mat karo.");
                            C6767qD0 c6767qD0 = u413.P;
                            if (c6767qD0 != null) {
                                jSONObject2.put("reply_language", c6767qD0.a + " — the message above is internal and written in Hinglish; tell the user in " + c6767qD0.a());
                            }
                            interfaceC3945ew2.d(str4, str5, null, jSONObject2);
                        } catch (Throwable unused) {
                        }
                    }
                    f82.g(null);
                    this.U.B0.decrementAndGet();
                    mt1 = this.X;
                    if (mt1 != null) {
                    }
                    return C0589Fq2.a;
                }
            }
            JSONObject jSONObject3 = (JSONObject) obj;
            MT1 mt12 = this.X;
            if (mt12 != null) {
                ConcurrentHashMap concurrentHashMap = NT1.a;
                NT1.a(jSONObject3, mt12);
                NT1.c(mt12, Boolean.valueOf(jSONObject3.optBoolean("success")));
            }
            String str6 = (String) this.U.b.g(this.V, this.W).N;
            U41.j(this.U, str6, jSONObject3);
            if (U41.r(this.U, jSONObject3)) {
                this.U.N0 = AbstractC0389Ds2.a.get();
            }
            C8140vi0 c8140vi0 = this.U.R;
            if (c8140vi0 != null) {
                c8140vi0.c(this.Y, str6, jSONObject3.optBoolean("success"), TX2.b(jSONObject3.optString("_reason"), "unverified"));
            }
            Q90.a(jSONObject3);
            jSONObject3.remove("_reason");
            Set set2 = AbstractC7016rD0.a;
            C6767qD0 c6767qD02 = this.U.P;
            if (c6767qD02 != null) {
                jSONObject3.put("reply_language", c6767qD02.a + " — the message above is internal and written in Hinglish; tell the user in " + c6767qD02.a());
            }
            if (this.Z) {
                U41.t(this.U, this.V, jSONObject3);
            } else {
                U41 u414 = this.U;
                InterfaceC3945ew2 interfaceC3945ew22 = u414.W;
                if (interfaceC3945ew22 == null) {
                    interfaceC3945ew22 = null;
                }
                String str7 = this.a0;
                String str8 = this.V;
                interfaceC3945ew22.d(str7, str8, null, jSONObject3);
            }
            f82.g(null);
            this.U.B0.decrementAndGet();
            mt1 = this.X;
            if (mt1 != null) {
            }
            return C0589Fq2.a;
        } catch (Throwable th3) {
            r1.g(null);
            this.U.B0.decrementAndGet();
            MT1 mt13 = this.X;
            if (mt13 != null && !mt13.s0()) {
                NT1.c(mt13, null);
            }
            throw th3;
        }
    }
}
