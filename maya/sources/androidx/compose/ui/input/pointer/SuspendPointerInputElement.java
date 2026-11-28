package androidx.compose.ui.input.pointer;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C0329Dd2;
import defpackage.InterfaceC0959Jf0;
import defpackage.TX2;
import java.util.Arrays;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;", "LIb1;", "LDd2;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class SuspendPointerInputElement extends AbstractC0840Ib1 {
    public final Object b;
    public final Object c;
    public final Object[] d;
    public final InterfaceC0959Jf0 e;

    public SuspendPointerInputElement(Object obj, Object obj2, Object[] objArr, InterfaceC0959Jf0 interfaceC0959Jf0, int i) {
        obj = (i & 1) != 0 ? null : obj;
        obj2 = (i & 2) != 0 ? null : obj2;
        objArr = (i & 4) != 0 ? null : objArr;
        this.b = obj;
        this.c = obj2;
        this.d = objArr;
        this.e = interfaceC0959Jf0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!TX2.b(this.b, suspendPointerInputElement.b) || !TX2.b(this.c, suspendPointerInputElement.c)) {
            return false;
        }
        Object[] objArr = this.d;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.d;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.d != null) {
            return false;
        }
        return this.e == suspendPointerInputElement.e;
    }

    public final int hashCode() {
        Object obj = this.b;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.c;
        int hashCode2 = (hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.d;
        return this.e.hashCode() + ((hashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new C0329Dd2(this.b, this.c, this.d, this.e);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C0329Dd2 c0329Dd2 = (C0329Dd2) abstractC0112Bb1;
        Object obj = c0329Dd2.a0;
        Object obj2 = this.b;
        boolean z = !TX2.b(obj, obj2);
        c0329Dd2.a0 = obj2;
        Object obj3 = c0329Dd2.b0;
        Object obj4 = this.c;
        if (!TX2.b(obj3, obj4)) {
            z = true;
        }
        c0329Dd2.b0 = obj4;
        Object[] objArr = c0329Dd2.c0;
        Object[] objArr2 = this.d;
        if (objArr != null && objArr2 == null) {
            z = true;
        }
        if (objArr == null && objArr2 != null) {
            z = true;
        }
        boolean z2 = (objArr == null || objArr2 == null || Arrays.equals(objArr2, objArr)) ? z : true;
        c0329Dd2.c0 = objArr2;
        if (z2) {
            c0329Dd2.S0();
        }
        c0329Dd2.d0 = this.e;
    }
}
