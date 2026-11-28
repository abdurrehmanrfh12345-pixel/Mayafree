package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: yb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8861yb implements InterfaceC7376se2 {
    public int N;
    public Object O;
    public Object P;
    public Object Q;
    public Object R;

    public C8861yb() {
        this.N = 5;
        this.P = new ArrayDeque();
        this.Q = new ArrayDeque();
        this.R = new ArrayDeque();
    }

    public void a(SW sw) {
        if (!(!((HashSet) this.O).contains(sw.a))) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        ((HashSet) this.P).add(sw);
    }

    public VL b() {
        if (((InterfaceC4551hM) this.Q) != null) {
            return new VL(new HashSet((HashSet) this.O), new HashSet((HashSet) this.P), this.N, (InterfaceC4551hM) this.Q, (HashSet) this.R);
        }
        throw new IllegalStateException("Missing required property: factory.");
    }

    @Override // defpackage.InterfaceC7376se2
    public Object c() {
        SQLiteDatabase c;
        Boolean bool;
        C1705Qk c1705Qk = (C1705Qk) this.P;
        int i = c1705Qk.a;
        C4431gs2 c4431gs2 = (C4431gs2) this.O;
        Iterable iterable = (Iterable) this.Q;
        C2125Ul c2125Ul = (C2125Ul) this.R;
        if (i == 2) {
            IM1 im1 = (IM1) c4431gs2.c;
            im1.getClass();
            if (iterable.iterator().hasNext()) {
                String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + IM1.w(iterable);
                c = im1.c();
                c.beginTransaction();
                try {
                    c.compileStatement(str).execute();
                    c.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                    c.setTransactionSuccessful();
                } finally {
                }
            }
            c4431gs2.d.a(c2125Ul, this.N + 1, false);
            return null;
        }
        IM1 im12 = (IM1) c4431gs2.c;
        im12.getClass();
        if (iterable.iterator().hasNext()) {
            im12.c().compileStatement("DELETE FROM events WHERE _id in " + IM1.w(iterable)).execute();
        }
        int i2 = c1705Qk.a;
        D50 d50 = c4431gs2.c;
        if (i2 == 1) {
            long a = c4431gs2.g.a() + c1705Qk.b;
            IM1 im13 = (IM1) d50;
            im13.getClass();
            im13.g(new T72(a, c2125Ul));
        }
        IM1 im14 = (IM1) d50;
        c = im14.c();
        c.beginTransaction();
        try {
            Long d = IM1.d(c, c2125Ul);
            if (d == null) {
                bool = Boolean.FALSE;
            } else {
                Cursor rawQuery = im14.c().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{d.toString()});
                try {
                    Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                    rawQuery.close();
                    bool = valueOf;
                } catch (Throwable th) {
                    rawQuery.close();
                    throw th;
                }
            }
            c.setTransactionSuccessful();
            c.endTransaction();
            if (!bool.booleanValue()) {
                return null;
            }
            c4431gs2.d.a(c2125Ul, 1, true);
            return null;
        } finally {
        }
    }

    public void d(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        i();
    }

    public void e(QE1 qe1) {
        qe1.O.decrementAndGet();
        d((ArrayDeque) this.Q, qe1);
    }

    public String f(String str) {
        HashMap hashMap = (HashMap) this.P;
        if (!hashMap.containsKey(str)) {
            return null;
        }
        for (String str2 : (List) hashMap.get(str)) {
            Iterator it = ((ArrayList) this.Q).iterator();
            while (it.hasNext()) {
                InterfaceC0822Hx i = ((InterfaceC0822Hx) it.next()).i();
                AbstractC9082zT2.d("CameraInfo doesn't contain Camera2 implementation.", i instanceof C0090Aw);
                if (str2.equals(((C0090Aw) ((C0090Aw) i).c.O).a)) {
                    return str2;
                }
            }
        }
        return null;
    }

    public int g() {
        Paint.Cap strokeCap = ((Paint) this.O).getStrokeCap();
        int i = strokeCap == null ? -1 : AbstractC9111zb.a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public int h() {
        Paint.Join strokeJoin = ((Paint) this.O).getStrokeJoin();
        int i = strokeJoin == null ? -1 : AbstractC9111zb.b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i() {
        int size;
        int i;
        ThreadPoolExecutor threadPoolExecutor;
        byte[] bArr = AbstractC1013Js2.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.P).iterator();
                while (it.hasNext()) {
                    QE1 qe1 = (QE1) it.next();
                    if (((ArrayDeque) this.Q).size() >= 64) {
                        break;
                    }
                    if (qe1.O.get() < this.N) {
                        it.remove();
                        qe1.O.incrementAndGet();
                        arrayList.add(qe1);
                        ((ArrayDeque) this.Q).add(qe1);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.Q).size();
                    ((ArrayDeque) this.R).size();
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    QE1 qe12 = (QE1) arrayList.get(i);
                    synchronized (this) {
                        try {
                            if (((ThreadPoolExecutor) this.O) == null) {
                                this.O = new ThreadPoolExecutor(0, Reader.READ_DONE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC0909Is2(AbstractC1013Js2.g + " Dispatcher", false));
                            }
                            threadPoolExecutor = (ThreadPoolExecutor) this.O;
                        } finally {
                        }
                    }
                    TE1 te1 = qe12.P;
                    C8861yb c8861yb = te1.N.N;
                    byte[] bArr2 = AbstractC1013Js2.a;
                    try {
                        try {
                            threadPoolExecutor.execute(qe12);
                        } catch (RejectedExecutionException e) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e);
                            te1.j(interruptedIOException);
                            qe12.N.h(interruptedIOException);
                            te1.N.N.e(qe12);
                        }
                    } catch (Throwable th) {
                        te1.N.N.e(qe12);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        size = arrayList.size();
        while (i < size) {
        }
    }

    public void j(float f) {
        ((Paint) this.O).setAlpha((int) Math.rint(f * 255.0f));
    }

    public void k(int i) {
        if (AbstractC7348sX2.a(this.N, i)) {
            return;
        }
        this.N = i;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = (Paint) this.O;
        if (i2 >= 29) {
            CF2.a.a(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(AbstractC8078vS2.d(i)));
        }
    }

    public void l(long j) {
        ((Paint) this.O).setColor(AbstractC5216k03.j(j));
    }

    public void m(AbstractC3043bL abstractC3043bL) {
        this.Q = abstractC3043bL;
        ((Paint) this.O).setColorFilter(abstractC3043bL != null ? abstractC3043bL.a : null);
    }

    public void n(int i) {
        ((Paint) this.O).setFilterBitmap(!AbstractC3567dQ2.a(i, 0));
    }

    public void o(C0630Gb c0630Gb) {
        ((Paint) this.O).setPathEffect(c0630Gb != null ? c0630Gb.a : null);
        this.R = c0630Gb;
    }

    public void p(Shader shader) {
        this.P = shader;
        ((Paint) this.O).setShader(shader);
    }

    public void q(int i) {
        ((Paint) this.O).setStrokeCap(AbstractC1417Nq.g(i, 2) ? Paint.Cap.SQUARE : AbstractC1417Nq.g(i, 1) ? Paint.Cap.ROUND : AbstractC1417Nq.g(i, 0) ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    public void r(int i) {
        ((Paint) this.O).setStrokeJoin(AbstractC7583tU.b(i, 0) ? Paint.Join.MITER : AbstractC7583tU.b(i, 2) ? Paint.Join.BEVEL : AbstractC7583tU.b(i, 1) ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public void s(float f) {
        ((Paint) this.O).setStrokeWidth(f);
    }

    public void t(int i) {
        ((Paint) this.O).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public C8861yb(Paint paint) {
        this.O = paint;
        this.N = 3;
    }
}
