package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class YH extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public ArrayList R;
    public ArrayList S;
    public Context T;
    public OH U;
    public Iterator V;
    public String W;
    public int X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ OH a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YH(List list, Context context, OH oh, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.Y = list;
        this.Z = context;
        this.a0 = oh;
        this.b0 = interfaceC1367Nd1;
        this.c0 = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((YH) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new YH(this.Y, this.Z, this.a0, this.b0, this.c0, cs);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:11|12|13|14|15|16|(4:39|40|(1:46)(1:44)|45)(1:18)|19|(1:21)|22|(1:24)|25|(1:38)(5:27|(1:29)|30|(1:32)|33)|34|(1:36)|5|(0)(0)|8|9|(4:62|(1:64)|65|66)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x008c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x009b, code lost:
    
        r14 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00ea  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00e3 -> B:5:0x00e6). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        OH oh;
        Context context;
        CS cs;
        Uri uri;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.X;
        Context context2 = this.Z;
        if (i == 0) {
            LX2.c(obj);
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            it = SK.l0(this.Y, 5).iterator();
            oh = this.a0;
            context = context2;
            if (!it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = this.W;
            it = this.V;
            oh = this.U;
            context = this.T;
            arrayList2 = this.S;
            arrayList = this.R;
            LX2.c(obj);
            boolean z = true;
            Object h = obj;
            EH eh = (EH) h;
            if (eh == null) {
                arrayList2.add(str);
            } else {
                arrayList.add(eh);
            }
            if (!it.hasNext()) {
                Uri uri2 = (Uri) it.next();
                try {
                } catch (Throwable th) {
                    th = th;
                    cs = null;
                    uri = uri2;
                }
                cs = null;
                uri = uri2;
                Cursor query = context.getContentResolver().query(uri2, null, null, null, null);
                if (query != null) {
                    try {
                        int columnIndex = query.getColumnIndex("_display_name");
                        rk1 = (columnIndex < 0 || !query.moveToFirst()) ? null : query.getString(columnIndex);
                        PZ2.s(query, null);
                    } finally {
                    }
                } else {
                    rk1 = null;
                }
                if (rk1 instanceof RK1) {
                    rk1 = cs;
                }
                String str2 = (String) rk1;
                if (str2 == null) {
                    str2 = "";
                }
                if (AbstractC2396Xa2.p(str2)) {
                    String lastPathSegment = uri.getLastPathSegment();
                    String str3 = lastPathSegment != null ? lastPathSegment : "";
                    if (AbstractC2396Xa2.p(str3)) {
                        str3 = "file";
                    }
                    str = str3;
                } else {
                    str = str2;
                }
                this.R = arrayList;
                this.S = arrayList2;
                this.T = context;
                this.U = oh;
                this.V = it;
                this.W = str;
                z = true;
                this.X = 1;
                oh.getClass();
                h = KX2.h(AbstractC7349sY.b, new MH(str, oh, uri, cs), this);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                EH eh2 = (EH) h;
                if (eh2 == null) {
                }
                if (!it.hasNext()) {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.b0;
                    interfaceC1367Nd1.setValue(SK.d0(arrayList, (List) interfaceC1367Nd1.getValue()));
                    this.c0.setValue(arrayList2.isEmpty() ? "" : AbstractC8320wQ2.h(context2, R.string.toolsui_code_not_readable, SK.R(arrayList2, ", ", null, null, null, 62)));
                    return C0589Fq2.a;
                }
            }
        }
    }
}
