package defpackage;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: te0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7624te0 implements InterfaceC7188ru0 {
    public final InterfaceC7188ru0 O;
    public final Object N = new Object();
    public final HashSet P = new HashSet();

    public AbstractC7624te0(InterfaceC7188ru0 interfaceC7188ru0) {
        this.O = interfaceC7188ru0;
    }

    @Override // defpackage.InterfaceC7188ru0
    public final Image N() {
        return this.O.N();
    }

    @Override // defpackage.InterfaceC7188ru0
    public int a() {
        return this.O.a();
    }

    @Override // defpackage.InterfaceC7188ru0
    public int b() {
        return this.O.b();
    }

    public final void c(InterfaceC7374se0 interfaceC7374se0) {
        synchronized (this.N) {
            this.P.add(interfaceC7374se0);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        HashSet hashSet;
        this.O.close();
        synchronized (this.N) {
            hashSet = new HashSet(this.P);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC7374se0) it.next()).c(this);
        }
    }

    @Override // defpackage.InterfaceC7188ru0
    public final int h() {
        return this.O.h();
    }

    @Override // defpackage.InterfaceC7188ru0
    public final CP[] k() {
        return this.O.k();
    }

    @Override // defpackage.InterfaceC7188ru0
    public InterfaceC3434cu0 p() {
        return this.O.p();
    }
}
