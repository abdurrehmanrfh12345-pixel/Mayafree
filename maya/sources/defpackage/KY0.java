package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class KY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public ContentResolver R;
    public String S;
    public String T;
    public int U;
    public int V;
    public int W;
    public final /* synthetic */ MayaForegroundService X;
    public final /* synthetic */ Uri Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KY0(MayaForegroundService mayaForegroundService, Uri uri, String str, CS cs) {
        super(2, cs);
        this.X = mayaForegroundService;
        this.Y = uri;
        this.Z = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((KY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new KY0(this.X, this.Y, this.Z, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0222 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0185 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b2  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ContentResolver contentResolver;
        Object h;
        MayaForegroundService mayaForegroundService;
        int i;
        int i2;
        boolean z;
        Object i3;
        ContentResolver contentResolver2;
        int i4;
        String str;
        String str2;
        List list;
        Iterator it;
        Object h2;
        Object h3;
        AbstractC0523Fa0 abstractC0523Fa0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i5 = this.W;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Uri uri = this.Y;
        String str3 = this.Z;
        MayaForegroundService mayaForegroundService2 = this.X;
        if (i5 == 0) {
            LX2.c(obj);
            contentResolver = mayaForegroundService2.getContentResolver();
            LV lv = AbstractC7349sY.b;
            HY0 hy0 = new HY0(contentResolver, uri, null);
            this.R = contentResolver;
            this.W = 1;
            h = KX2.h(lv, hy0, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i5 != 1) {
                if (i5 == 2) {
                    LX2.c(obj);
                    h2 = obj;
                    String jSONObject = ((JSONObject) h2).toString();
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    mayaForegroundService2.getClass();
                    KX2.d(mayaForegroundService2.N, null, 0, new LY0(mayaForegroundService2, str3, null, jSONObject, null), 3);
                    return c0589Fq2;
                }
                if (i5 == 3) {
                    LX2.c(obj);
                }
                if (i5 != 4) {
                    if (i5 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    h3 = obj;
                    mayaForegroundService = mayaForegroundService2;
                    abstractC0523Fa0 = (AbstractC0523Fa0) h3;
                    M92 m92 = MayaForegroundService.P5;
                    Boolean bool = Boolean.FALSE;
                    m92.getClass();
                    m92.j(null, bool);
                    if (abstractC0523Fa0 instanceof C0419Ea0) {
                        mayaForegroundService.F2(new QC(((C0419Ea0) abstractC0523Fa0).a, true, false));
                    } else if (abstractC0523Fa0 instanceof C0315Da0) {
                        mayaForegroundService.F2(new QC(AbstractC5894mj.s("[file] ", ((C0315Da0) abstractC0523Fa0).a), true, false));
                    }
                    return c0589Fq2;
                }
                i4 = this.V;
                int i6 = this.U;
                String str4 = this.T;
                String str5 = this.S;
                ContentResolver contentResolver3 = this.R;
                LX2.c(obj);
                str2 = str4;
                str = str5;
                contentResolver2 = contentResolver3;
                mayaForegroundService = mayaForegroundService2;
                i = i6;
                i3 = obj;
                C1147La0 c1147La0 = new C1147La0(((V41) i3).a);
                M92 m922 = MayaForegroundService.P5;
                Boolean bool2 = Boolean.TRUE;
                m922.getClass();
                m922.j(null, bool2);
                LV lv2 = AbstractC7349sY.b;
                IY0 iy0 = new IY0(i == 0, i4 == 0, contentResolver2, this.Y, str2, c1147La0, str, this.Z, this.X, null);
                this.R = null;
                this.S = null;
                this.T = null;
                this.W = 5;
                h3 = KX2.h(lv2, iy0, this);
                if (h3 == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC0523Fa0 = (AbstractC0523Fa0) h3;
                M92 m923 = MayaForegroundService.P5;
                Boolean bool3 = Boolean.FALSE;
                m923.getClass();
                m923.j(null, bool3);
                if (abstractC0523Fa0 instanceof C0419Ea0) {
                }
                return c0589Fq2;
            }
            contentResolver = this.R;
            LX2.c(obj);
            h = obj;
        }
        String str6 = (String) h;
        if (str6 == null) {
            str6 = "file";
        }
        String type = contentResolver.getType(uri);
        if (type == null) {
            type = "";
        }
        if (!AbstractC2396Xa2.u(type, "video/", false)) {
            if (!AbstractC2396Xa2.u(type, "audio/", false)) {
                List list2 = MayaForegroundService.t5;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC2396Xa2.m(str6, (String) it2.next(), true)) {
                        }
                    }
                }
            }
            LV lv3 = AbstractC7349sY.b;
            JY0 jy0 = new JY0(mayaForegroundService2, uri, null);
            this.R = null;
            this.W = 2;
            h2 = KX2.h(lv3, jy0, this);
            if (h2 == enumC7579tT) {
                return enumC7579tT;
            }
            String jSONObject2 = ((JSONObject) h2).toString();
            C3160bo0 c3160bo02 = MayaForegroundService.p5;
            mayaForegroundService2.getClass();
            KX2.d(mayaForegroundService2.N, null, 0, new LY0(mayaForegroundService2, str3, null, jSONObject2, null), 3);
            return c0589Fq2;
        }
        mayaForegroundService = mayaForegroundService2;
        QC qc = new QC(AbstractC1815Rl1.g("📎 ", str6, AbstractC2396Xa2.p(str3) ^ true ? " — ".concat(str3) : ""), false, false);
        C3160bo0 c3160bo03 = MayaForegroundService.p5;
        mayaForegroundService.F2(qc);
        i = (type.equals("application/pdf") || AbstractC2396Xa2.m(str6, ".pdf", true)) ? 1 : 0;
        if (!AbstractC2396Xa2.u(type, "image/", false)) {
            List list3 = MayaForegroundService.s5;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (AbstractC2396Xa2.m(str6, (String) it3.next(), true)) {
                    }
                }
            }
            i2 = 0;
            if (!AbstractC2396Xa2.u(type, "text/", false) && !type.equals("application/json")) {
                list = MayaForegroundService.r5;
                if ((list instanceof Collection) || !list.isEmpty()) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC2396Xa2.m(str6, (String) it.next(), true)) {
                        }
                    }
                }
                z = false;
                if (i != 0 && i2 == 0 && !z) {
                    mayaForegroundService.F2(new QC("Ye file type abhi nahi padh paati 🥺 — image, PDF, text file (.md / .txt / .csv / code) ya koi voice note / audio bhejo, wo turant samajh jaungi.", true, false));
                    return c0589Fq2;
                }
                if (!AbstractC4023fF1.f.a(str3)) {
                    this.R = null;
                    this.W = 3;
                    return MayaForegroundService.X(this.X, this.Y, str6, type, i, i2, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
                }
                IW1 d = IW1.g.d(mayaForegroundService.getApplicationContext());
                this.R = contentResolver;
                this.S = str6;
                this.T = type;
                this.U = i;
                this.V = i2;
                this.W = 4;
                i3 = AbstractC7070rQ2.i(d.f, this);
                if (i3 == enumC7579tT) {
                    return enumC7579tT;
                }
                contentResolver2 = contentResolver;
                i4 = i2;
                str = str6;
                str2 = type;
                C1147La0 c1147La02 = new C1147La0(((V41) i3).a);
                M92 m9222 = MayaForegroundService.P5;
                Boolean bool22 = Boolean.TRUE;
                m9222.getClass();
                m9222.j(null, bool22);
                LV lv22 = AbstractC7349sY.b;
                IY0 iy02 = new IY0(i == 0, i4 == 0, contentResolver2, this.Y, str2, c1147La02, str, this.Z, this.X, null);
                this.R = null;
                this.S = null;
                this.T = null;
                this.W = 5;
                h3 = KX2.h(lv22, iy02, this);
                if (h3 == enumC7579tT) {
                }
                abstractC0523Fa0 = (AbstractC0523Fa0) h3;
                M92 m9232 = MayaForegroundService.P5;
                Boolean bool32 = Boolean.FALSE;
                m9232.getClass();
                m9232.j(null, bool32);
                if (abstractC0523Fa0 instanceof C0419Ea0) {
                }
                return c0589Fq2;
            }
            z = true;
            if (i != 0) {
            }
            if (!AbstractC4023fF1.f.a(str3)) {
            }
        }
        i2 = 1;
        if (!AbstractC2396Xa2.u(type, "text/", false)) {
            list = MayaForegroundService.r5;
            if (list instanceof Collection) {
            }
            it = list.iterator();
            while (it.hasNext()) {
            }
            z = false;
            if (i != 0) {
            }
            if (!AbstractC4023fF1.f.a(str3)) {
            }
        }
        z = true;
        if (i != 0) {
        }
        if (!AbstractC4023fF1.f.a(str3)) {
        }
    }
}
