package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.SurfaceTexture;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.view.Surface;

/* renamed from: yy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C8953yy implements PQ {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C8953yy(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r1 == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        if (r1 != null) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, android.media.MediaScannerConnection$OnScanCompletedListener] */
    @Override // defpackage.PQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Cursor cursor;
        String str;
        switch (this.a) {
            case 0:
                ((Surface) this.b).release();
                ((SurfaceTexture) this.c).release();
                return;
            case 1:
                MC1 mc1 = (MC1) obj;
                ((C6484p5) this.b).v(mc1);
                C7700tx0 c7700tx0 = (C7700tx0) this.c;
                AbstractC9082zT2.h("Pending request should be null", ((MC1) c7700tx0.P) == null);
                c7700tx0.P = mc1;
                return;
            case 2:
                C3087bW c3087bW = (C3087bW) this.b;
                c3087bW.getClass();
                C3619dd2 c3619dd2 = (C3619dd2) this.c;
                c3619dd2.close();
                Surface surface = (Surface) c3087bW.h.remove(c3619dd2);
                if (surface != null) {
                    C1919Sl1 c1919Sl1 = c3087bW.a;
                    c1919Sl1.d(true);
                    c1919Sl1.c();
                    c1919Sl1.r(surface, true);
                    return;
                }
                return;
            case 3:
                Throwable th = (Throwable) obj;
                EF1 ef1 = (EF1) this.b;
                if (ef1.R == null) {
                    if (th instanceof N30) {
                        ef1.Z = 5;
                    } else {
                        ef1.Z = 6;
                    }
                    ef1.R = th;
                    ef1.F();
                    ((C2165Uv) this.c).b(null);
                    return;
                }
                return;
            default:
                Uri uri = (Uri) obj;
                if (uri.equals(Uri.EMPTY)) {
                    return;
                }
                Cursor cursor2 = null;
                try {
                    cursor = ((C4744i71) this.b).O.c.query(uri, new String[]{"_data"}, null, null, null);
                } catch (RuntimeException e) {
                    e = e;
                    cursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor2 != null) {
                    }
                    throw th;
                }
                if (cursor != null) {
                    try {
                        try {
                            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_data");
                            cursor.moveToFirst();
                            str = cursor.getString(columnIndexOrThrow);
                            cursor.close();
                        } catch (RuntimeException e2) {
                            e = e2;
                            uri.toString();
                            e.toString();
                            break;
                        }
                        if (str != null) {
                            MediaScannerConnection.scanFile((Context) this.c, new String[]{str}, null, new Object());
                            return;
                        } else {
                            uri.toString();
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                }
                break;
        }
    }
}
