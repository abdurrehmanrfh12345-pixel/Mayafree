package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: sz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7457sz extends AbstractC7876ue2 {
    public final /* synthetic */ int a;
    public final Object b;

    public C7457sz(C7707tz c7707tz) {
        this.a = 0;
        this.b = c7707tz;
    }

    private final void i(C8626xe2 c8626xe2) {
    }

    @Override // defpackage.AbstractC7876ue2
    public void a(C8626xe2 c8626xe2) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onActive((CameraCaptureSession) ((C6527pF2) c8626xe2.q().O).O);
                return;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC7876ue2) it.next()).a(c8626xe2);
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.AbstractC7876ue2
    public void b(C8626xe2 c8626xe2) {
        switch (this.a) {
            case 1:
                AbstractC5374ke.b((CameraCaptureSession.StateCallback) this.b, (CameraCaptureSession) ((C6527pF2) c8626xe2.q().O).O);
                return;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC7876ue2) it.next()).b(c8626xe2);
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.AbstractC7876ue2
    public void c(C8626xe2 c8626xe2) {
        switch (this.a) {
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onClosed((CameraCaptureSession) ((C6527pF2) c8626xe2.q().O).O);
                return;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC7876ue2) it.next()).c(c8626xe2);
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.AbstractC7876ue2
    public final void d(C8626xe2 c8626xe2) {
        switch (this.a) {
            case 0:
                synchronized (((C7707tz) this.b).a) {
                    try {
                        switch (AbstractC8195vw.C(((C7707tz) this.b).l)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                                throw new IllegalStateException("onConfigureFailed() should not be possible in state: ".concat(AbstractC6454oy.l(((C7707tz) this.b).l)));
                            case 3:
                            case 5:
                            case 6:
                                ((C7707tz) this.b).b();
                                break;
                        }
                        int i = ((C7707tz) this.b).l;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigureFailed((CameraCaptureSession) ((C6527pF2) c8626xe2.q().O).O);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC7876ue2) it.next()).d(c8626xe2);
                }
                return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0045. Please report as an issue. */
    @Override // defpackage.AbstractC7876ue2
    public final void e(C8626xe2 c8626xe2) {
        switch (this.a) {
            case 0:
                synchronized (((C7707tz) this.b).a) {
                    try {
                        switch (AbstractC8195vw.C(((C7707tz) this.b).l)) {
                            case 0:
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                                throw new IllegalStateException("onConfigured() should not be possible in state: ".concat(AbstractC6454oy.l(((C7707tz) this.b).l)));
                            case 3:
                                C7707tz c7707tz = (C7707tz) this.b;
                                c7707tz.l = 5;
                                c7707tz.f = c8626xe2;
                                if (c7707tz.g != null) {
                                    C0510Ex c0510Ex = c7707tz.i;
                                    c0510Ex.getClass();
                                    List unmodifiableList = Collections.unmodifiableList(new ArrayList(c0510Ex.a));
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = unmodifiableList.iterator();
                                    while (it.hasNext()) {
                                        AbstractC8232w42.l(it.next());
                                        arrayList.add(null);
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it2 = arrayList.iterator();
                                    if (it2.hasNext()) {
                                        AbstractC8232w42.l(it2.next());
                                        throw null;
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        C7707tz c7707tz2 = (C7707tz) this.b;
                                        c7707tz2.e(c7707tz2.k(arrayList2));
                                    }
                                }
                                C7707tz c7707tz3 = (C7707tz) this.b;
                                c7707tz3.g(c7707tz3.g);
                                C7707tz c7707tz4 = (C7707tz) this.b;
                                ArrayList arrayList3 = c7707tz4.b;
                                if (!arrayList3.isEmpty()) {
                                    try {
                                        c7707tz4.e(arrayList3);
                                    } finally {
                                        arrayList3.clear();
                                    }
                                }
                                int i = ((C7707tz) this.b).l;
                                break;
                            case 5:
                                ((C7707tz) this.b).f = c8626xe2;
                                int i2 = ((C7707tz) this.b).l;
                                break;
                            case 6:
                                c8626xe2.i();
                                int i22 = ((C7707tz) this.b).l;
                                break;
                            default:
                                int i222 = ((C7707tz) this.b).l;
                                break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigured((CameraCaptureSession) ((C6527pF2) c8626xe2.q().O).O);
                return;
            default:
                Iterator it3 = ((ArrayList) this.b).iterator();
                while (it3.hasNext()) {
                    ((AbstractC7876ue2) it3.next()).e(c8626xe2);
                }
                return;
        }
    }

    @Override // defpackage.AbstractC7876ue2
    public final void f(C8626xe2 c8626xe2) {
        switch (this.a) {
            case 0:
                synchronized (((C7707tz) this.b).a) {
                    try {
                        if (AbstractC8195vw.C(((C7707tz) this.b).l) == 0) {
                            throw new IllegalStateException("onReady() should not be possible in state: ".concat(AbstractC6454oy.l(((C7707tz) this.b).l)));
                        }
                        int i = ((C7707tz) this.b).l;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onReady((CameraCaptureSession) ((C6527pF2) c8626xe2.q().O).O);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC7876ue2) it.next()).f(c8626xe2);
                }
                return;
        }
    }

    @Override // defpackage.AbstractC7876ue2
    public final void g(C8626xe2 c8626xe2) {
        switch (this.a) {
            case 0:
                synchronized (((C7707tz) this.b).a) {
                    try {
                        C7707tz c7707tz = (C7707tz) this.b;
                        if (c7707tz.l == 1) {
                            throw new IllegalStateException("onSessionFinished() should not be possible in state: ".concat(AbstractC6454oy.l(((C7707tz) this.b).l)));
                        }
                        c7707tz.b();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC7876ue2) it.next()).g(c8626xe2);
                }
                return;
        }
    }

    @Override // defpackage.AbstractC7876ue2
    public void h(C8626xe2 c8626xe2, Surface surface) {
        switch (this.a) {
            case 1:
                AbstractC4874ie.a((CameraCaptureSession.StateCallback) this.b, (CameraCaptureSession) ((C6527pF2) c8626xe2.q().O).O, surface);
                return;
            case 2:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((AbstractC7876ue2) it.next()).h(c8626xe2, surface);
                }
                return;
            default:
                return;
        }
    }

    public C7457sz(int i, List list) {
        Object c6450ox;
        this.a = i;
        switch (i) {
            case 2:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.addAll(list);
                return;
            default:
                if (list.isEmpty()) {
                    c6450ox = new CameraCaptureSession.StateCallback();
                } else if (list.size() == 1) {
                    c6450ox = (CameraCaptureSession.StateCallback) list.get(0);
                } else {
                    c6450ox = new C6450ox(list);
                }
                this.b = c6450ox;
                return;
        }
    }
}
