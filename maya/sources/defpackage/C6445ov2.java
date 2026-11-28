package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;

/* renamed from: ov2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6445ov2 extends AbstractC0530Fc {
    public final View m0;
    public final C1583Pf1 n0;
    public InterfaceC3804eN1 o0;
    public InterfaceC0543Ff0 p0;
    public InterfaceC0543Ff0 q0;
    public InterfaceC0543Ff0 r0;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6445ov2(Context context, InterfaceC0543Ff0 interfaceC0543Ff0, RO ro, InterfaceC4055fN1 interfaceC4055fN1, int i, InterfaceC1723Qo1 interfaceC1723Qo1) {
        super(context, ro, i, r7, r10, interfaceC1723Qo1);
        View view = (View) interfaceC0543Ff0.l(context);
        C1583Pf1 c1583Pf1 = new C1583Pf1();
        this.m0 = view;
        this.n0 = c1583Pf1;
        setClipChildren(false);
        String valueOf = String.valueOf(i);
        Object d = interfaceC4055fN1 != null ? interfaceC4055fN1.d(valueOf) : null;
        SparseArray<Parcelable> sparseArray = d instanceof SparseArray ? (SparseArray) d : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (interfaceC4055fN1 != null) {
            setSavableRegistryEntry(interfaceC4055fN1.a(valueOf, new C6195nv2(this, 0)));
        }
        C2085Ub c2085Ub = C2085Ub.T;
        this.p0 = c2085Ub;
        this.q0 = c2085Ub;
        this.r0 = c2085Ub;
    }

    public static final void l(C6445ov2 c6445ov2) {
        c6445ov2.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(InterfaceC3804eN1 interfaceC3804eN1) {
        InterfaceC3804eN1 interfaceC3804eN12 = this.o0;
        if (interfaceC3804eN12 != null) {
            ((C0556Fi1) interfaceC3804eN12).B();
        }
        this.o0 = interfaceC3804eN1;
    }

    public final C1583Pf1 getDispatcher() {
        return this.n0;
    }

    public final InterfaceC0543Ff0 getReleaseBlock() {
        return this.r0;
    }

    public final InterfaceC0543Ff0 getResetBlock() {
        return this.q0;
    }

    public /* bridge */ /* synthetic */ L getSubCompositionView() {
        return null;
    }

    public final InterfaceC0543Ff0 getUpdateBlock() {
        return this.p0;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.r0 = interfaceC0543Ff0;
        setRelease(new C6195nv2(this, 1));
    }

    public final void setResetBlock(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.q0 = interfaceC0543Ff0;
        setReset(new C6195nv2(this, 2));
    }

    public final void setUpdateBlock(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.p0 = interfaceC0543Ff0;
        setUpdate(new C6195nv2(this, 3));
    }
}
