package defpackage;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import defpackage.AbstractC0112Bb1;
import defpackage.ViewOnDragListenerC3960f00;

/* renamed from: f00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnDragListenerC3960f00 implements View.OnDragListener, InterfaceC3709e00 {
    public final C4462h00 a = new AbstractC0112Bb1();
    public final C5890mi b = new C5890mi(0);
    public final DragAndDropModifierOnDragListener$modifier$1 c = new AbstractC0840Ib1() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return ViewOnDragListenerC3960f00.this.a.hashCode();
        }

        @Override // defpackage.AbstractC0840Ib1
        public final AbstractC0112Bb1 m() {
            return ViewOnDragListenerC3960f00.this.a;
        }

        @Override // defpackage.AbstractC0840Ib1
        public final /* bridge */ /* synthetic */ void n(AbstractC0112Bb1 abstractC0112Bb1) {
        }
    };

    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, QG1] */
    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        C4804iM1 c4804iM1 = new C4804iM1(dragEvent, 23);
        int action = dragEvent.getAction();
        EnumC2660Zo2 enumC2660Zo2 = EnumC2660Zo2.N;
        C4462h00 c4462h00 = this.a;
        switch (action) {
            case 1:
                c4462h00.getClass();
                ?? obj = new Object();
                C4211g00 c4211g00 = new C4211g00(c4804iM1, c4462h00, obj);
                if (c4211g00.l(c4462h00) == enumC2660Zo2) {
                    RP2.f(c4462h00, c4211g00);
                }
                boolean z = obj.N;
                C5890mi c5890mi = this.b;
                c5890mi.getClass();
                C4388gi c4388gi = new C4388gi(c5890mi);
                while (c4388gi.hasNext()) {
                    ((C4462h00) c4388gi.next()).U0(c4804iM1);
                }
                return z;
            case 2:
                c4462h00.T0(c4804iM1);
                return false;
            case 3:
                return c4462h00.Q0(c4804iM1);
            case 4:
                c4462h00.getClass();
                I i = new I(c4804iM1, 21);
                if (i.l(c4462h00) != enumC2660Zo2) {
                    return false;
                }
                RP2.f(c4462h00, i);
                return false;
            case 5:
                c4462h00.R0(c4804iM1);
                return false;
            case 6:
                c4462h00.S0(c4804iM1);
                return false;
            default:
                return false;
        }
    }
}
