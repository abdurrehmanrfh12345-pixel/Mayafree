package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: rv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7193rv1 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public int Q;
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ AccessibilityNodeInfo T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7193rv1(AccessibilityNodeInfo accessibilityNodeInfo, CS cs) {
        super(cs);
        this.T = accessibilityNodeInfo;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7193rv1) r((CS) obj2, (WT1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7193rv1 c7193rv1 = new C7193rv1(this.T, cs);
        c7193rv1.S = obj;
        return c7193rv1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r11 != r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0075 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        WT1 wt1;
        int childCount;
        Object rk1;
        Object obj2;
        Object obj3 = EnumC7579tT.N;
        int i2 = this.R;
        Object obj4 = C0589Fq2.a;
        AccessibilityNodeInfo accessibilityNodeInfo = this.T;
        if (i2 == 0) {
            LX2.c(obj);
            WT1 wt12 = (WT1) this.S;
            if (accessibilityNodeInfo == null) {
                return obj4;
            }
            this.S = wt12;
            this.R = 1;
            wt12.b(this, accessibilityNodeInfo);
            return obj3;
        }
        if (i2 == 1) {
            WT1 wt13 = (WT1) this.S;
            LX2.c(obj);
            i = 0;
            wt1 = wt13;
            childCount = accessibilityNodeInfo.getChildCount();
            if (i < childCount) {
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            childCount = this.Q;
            i = this.P;
            wt1 = (WT1) this.S;
            LX2.c(obj);
            i++;
            if (i < childCount) {
                try {
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                rk1 = accessibilityNodeInfo.getChild(i);
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                C7193rv1 c7193rv1 = new C7193rv1((AccessibilityNodeInfo) rk1, null);
                this.S = wt1;
                this.P = i;
                this.Q = childCount;
                this.R = 2;
                wt1.getClass();
                WT1 c = YT1.c(c7193rv1);
                if (c.hasNext()) {
                    wt1.P = c;
                    wt1.N = 2;
                    wt1.Q = this;
                    obj2 = obj3;
                } else {
                    obj2 = obj4;
                }
                if (obj2 != obj3) {
                }
                if (obj4 == obj3) {
                    return obj3;
                }
                i++;
                if (i < childCount) {
                    return obj4;
                }
            }
        }
    }
}
