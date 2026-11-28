package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.Surface;
import androidx.security.crypto.MasterKey;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: pF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C6527pF2 implements InterfaceC2310Wf0, InterfaceC7226s30 {
    public final /* synthetic */ int N;
    public Object O;
    public Object P;

    public /* synthetic */ C6527pF2(int i, Object obj, Object obj2) {
        this.N = i;
        this.P = obj;
        this.O = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void c(UD0 ud0) {
        C3016bE0 c3016bE0 = ud0.k0;
        int i = 0;
        if (c3016bE0.c == 5 && !c3016bE0.e && !c3016bE0.d && !ud0.t0 && ud0.F()) {
            AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) ud0.j0.f;
            if ((abstractC0112Bb1.Q & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                while (abstractC0112Bb1 != null) {
                    if ((abstractC0112Bb1.P & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb1;
                        ?? r6 = 0;
                        while (abstractC9091zW != 0) {
                            if (abstractC9091zW instanceof InterfaceC7144rj0) {
                                InterfaceC7144rj0 interfaceC7144rj0 = (InterfaceC7144rj0) abstractC9091zW;
                                interfaceC7144rj0.v(AbstractC4793iJ2.e(interfaceC7144rj0, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
                            } else if ((abstractC9091zW.P & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0;
                                int i2 = 0;
                                abstractC9091zW = abstractC9091zW;
                                r6 = r6;
                                while (abstractC0112Bb12 != null) {
                                    if ((abstractC0112Bb12.P & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                                        i2++;
                                        r6 = r6;
                                        if (i2 == 1) {
                                            abstractC9091zW = abstractC0112Bb12;
                                        } else {
                                            if (r6 == 0) {
                                                r6 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC9091zW != 0) {
                                                r6.c(abstractC9091zW);
                                                abstractC9091zW = 0;
                                            }
                                            r6.c(abstractC0112Bb12);
                                        }
                                    }
                                    abstractC0112Bb12 = abstractC0112Bb12.S;
                                    abstractC9091zW = abstractC9091zW;
                                    r6 = r6;
                                }
                                if (i2 == 1) {
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r6);
                        }
                    }
                    if ((abstractC0112Bb1.Q & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0) {
                        break;
                    } else {
                        abstractC0112Bb1 = abstractC0112Bb1.S;
                    }
                }
            }
        }
        ud0.s0 = false;
        C2199Vd1 v = ud0.v();
        int i3 = v.P;
        if (i3 > 0) {
            Object[] objArr = v.N;
            do {
                c((UD0) objArr[i]);
                i++;
            } while (i < i3);
        }
    }

    public int a(ArrayList arrayList, Executor executor, C5946mw c5946mw) {
        return ((CameraCaptureSession) this.O).captureBurst(arrayList, new C5946mw(executor, c5946mw), ((C6200nx) this.P).a);
    }

    @Override // defpackage.InterfaceC7226s30
    public Object b() {
        return (C7178rr2) this.O;
    }

    @Override // defpackage.InterfaceC7226s30
    public boolean d(CharSequence charSequence, int i, int i2, C2144Up2 c2144Up2) {
        if ((c2144Up2.c & 4) > 0) {
            return true;
        }
        if (((C7178rr2) this.O) == null) {
            this.O = new C7178rr2(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((C7562tO2) this.P).getClass();
        ((C7178rr2) this.O).setSpan(new C2248Vp2(c2144Up2), i, i2, 33);
        return true;
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        switch (this.N) {
            case 3:
                return;
            case 6:
                C2165Uv c2165Uv = (C2165Uv) this.O;
                try {
                    c2165Uv.b(((InterfaceC1478Of0) this.P).apply(obj));
                    return;
                } catch (Throwable th) {
                    c2165Uv.c(th);
                    return;
                }
            case 9:
                ((Surface) this.O).release();
                ((SurfaceTexture) this.P).release();
                return;
            case 11:
                ((C2165Uv) this.O).b((C0722Gy) this.P);
                return;
            case TYPE_UINT32_VALUE:
                return;
            default:
                ((C9130zf2) this.P).O.n();
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068 A[LOOP:1: B:13:0x0065->B:15:0x0068, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6527pF2 f(String str) {
        Cursor cursor;
        Uri[] uriArr;
        int length;
        int i;
        Context context = (Context) this.O;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = (Uri) this.P;
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            try {
                cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursor.moveToNext()) {
                    try {
                        try {
                            arrayList.add(DocumentsContract.buildDocumentUriUsingTree(uri, cursor.getString(0)));
                        } catch (Exception e) {
                            e = e;
                            e.toString();
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (RuntimeException e2) {
                                    throw e2;
                                }
                            }
                            uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
                            length = uriArr.length;
                            C6527pF2[] c6527pF2Arr = new C6527pF2[length];
                            while (i < uriArr.length) {
                            }
                            while (r10 < length) {
                            }
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            try {
                                cursor2.close();
                            } catch (RuntimeException e3) {
                                throw e3;
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                }
                try {
                    cursor.close();
                } catch (RuntimeException e4) {
                    throw e4;
                }
            } catch (Exception unused2) {
            }
        } catch (Exception e5) {
            e = e5;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
        uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
        length = uriArr.length;
        C6527pF2[] c6527pF2Arr2 = new C6527pF2[length];
        for (i = 0; i < uriArr.length; i++) {
            c6527pF2Arr2[i] = new C6527pF2(context, uriArr[i], false, 15);
        }
        for (int i2 = 0; i2 < length; i2++) {
            C6527pF2 c6527pF2 = c6527pF2Arr2[i2];
            if (str.equals(SJ2.d((Context) c6527pF2.O, (Uri) c6527pF2.P, "_display_name"))) {
                return c6527pF2;
            }
        }
        return null;
    }

    public ArrayList g(String str) {
        C2798aM1 g = C2798aM1.g(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            g.B(1);
        } else {
            g.q(1, str);
        }
        WorkDatabase workDatabase = (WorkDatabase) this.O;
        workDatabase.b();
        Cursor n = workDatabase.n(g, null);
        try {
            ArrayList arrayList = new ArrayList(n.getCount());
            while (n.moveToNext()) {
                arrayList.add(n.isNull(0) ? null : n.getString(0));
            }
            return arrayList;
        } finally {
            n.close();
            g.m();
        }
    }

    public void h(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C6277oF2 c6277oF2 = new C6277oF2((String) it.next(), str);
            WorkDatabase workDatabase = (WorkDatabase) this.O;
            workDatabase.b();
            workDatabase.c();
            try {
                ((VW) this.P).g(c6277oF2);
                workDatabase.p();
            } finally {
                workDatabase.k();
            }
        }
    }

    public AbstractC7552tM0 i(String str, String str2, C2494Xz0 c2494Xz0) {
        JSONArray jSONArray = new JSONArray();
        JSONObject q = AbstractC8195vw.q("role", "system");
        W7 w7 = (W7) this.P;
        JSONArray put = jSONArray.put(q.put("content", w7.b("eyesAsk")));
        JSONObject q2 = AbstractC8195vw.q("role", "user");
        JSONArray jSONArray2 = new JSONArray();
        JSONObject q3 = AbstractC8195vw.q("type", "text");
        String obj = AbstractC1564Pa2.s0(str2).toString();
        if (obj.length() == 0) {
            obj = "-";
        }
        return AbstractC7316sP2.c(O7.j((O7) this.O, put.put(q2.put("content", jSONArray2.put(q3.put("text", w7.a("eyesAsked", new C1727Qp1("asked", obj)))).put(AbstractC8195vw.q("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64,".concat(str)))))), null, c2494Xz0, 700, false, null, YG0.U, 48));
    }

    public int j(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.O).setRepeatingRequest(captureRequest, new C5946mw(executor, captureCallback), ((C6200nx) this.P).a);
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        switch (this.N) {
            case 3:
                AbstractC2811aP2.a();
                C6484p5 c6484p5 = (C6484p5) this.P;
                if (((MC1) this.O) == ((MC1) c6484p5.c)) {
                    c6484p5.c = null;
                    return;
                }
                return;
            case 6:
                ((C2165Uv) this.O).c(th);
                return;
            case 9:
                throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
            case 11:
                ((C2165Uv) this.O).c(th);
                return;
            case TYPE_UINT32_VALUE:
                AbstractC2811aP2.a();
                WW ww = (WW) this.P;
                if (((MC1) this.O) == ((MC1) ww.O)) {
                    ww.O = null;
                    return;
                }
                return;
            default:
                if (((WJ1) ((C6510pB1) this.O).P).g) {
                    return;
                }
                boolean z = th instanceof C4182ft0;
                C9130zf2 c9130zf2 = (C9130zf2) this.P;
                if (z) {
                    C4911in1 c4911in1 = c9130zf2.P;
                    c4911in1.getClass();
                    AbstractC2811aP2.a();
                    ((C2329Wk) c4911in1.f).h.a((C4182ft0) th);
                } else {
                    C4911in1 c4911in12 = c9130zf2.P;
                    C4182ft0 c4182ft0 = new C4182ft0(2, "Failed to submit capture request", th);
                    c4911in12.getClass();
                    AbstractC2811aP2.a();
                    ((C2329Wk) c4911in12.f).h.a(c4182ft0);
                }
                c9130zf2.O.n();
                return;
        }
    }

    public /* synthetic */ C6527pF2(Object obj, Object obj2, boolean z, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    public C6527pF2(String str, C6035nH2 c6035nH2, C7363sb1 c7363sb1) {
        this.N = 1;
        this.P = str;
        this.O = c6035nH2;
    }

    public C6527pF2(int i) {
        this.N = i;
        switch (i) {
            case TYPE_SINT32_VALUE:
                this.O = new Random();
                this.P = new C3886ei();
                return;
            default:
                this.O = new C2199Vd1(new UD0[16]);
                return;
        }
    }

    public C6527pF2(WorkDatabase workDatabase) {
        this.N = 0;
        this.O = workDatabase;
        this.P = new VW(workDatabase, 6);
        new C1372Ne2(workDatabase, 20);
    }

    public C6527pF2(CameraCaptureSession cameraCaptureSession, C6200nx c6200nx) {
        this.N = 2;
        cameraCaptureSession.getClass();
        this.O = cameraCaptureSession;
        this.P = c6200nx;
    }

    public C6527pF2(String str) {
        this.N = 7;
        this.O = str;
        this.P = "image/jpeg";
    }

    public C6527pF2(C2165Uv c2165Uv) {
        this.N = 6;
        C2518Yf0 c2518Yf0 = OJ2.a;
        this.O = c2165Uv;
        this.P = c2518Yf0;
    }
}
