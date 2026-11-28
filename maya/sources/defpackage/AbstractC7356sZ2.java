package defpackage;

import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: sZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7356sZ2 {
    public static final void a(long j, EnumC2135Un1 enumC2135Un1) {
        if (enumC2135Un1 == EnumC2135Un1.N) {
            if (JQ.h(j) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        } else if (JQ.i(j) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
        }
    }

    public static final C7286sI0 b(InterfaceC9036zI0 interfaceC9036zI0) {
        C7286sI0 c7286sI0;
        BI0 f = interfaceC9036zI0.f();
        loop0: while (true) {
            AtomicReference atomicReference = f.a;
            c7286sI0 = (C7286sI0) atomicReference.get();
            if (c7286sI0 == null) {
                C2192Vb2 a = AbstractC5565lP0.a();
                RV rv = AbstractC7349sY.a;
                c7286sI0 = new C7286sI0(f, AbstractC6588pV.c(a, AbstractC5315kP0.a.R));
                while (!atomicReference.compareAndSet(null, c7286sI0)) {
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                RV rv2 = AbstractC7349sY.a;
                KX2.d(c7286sI0, AbstractC5315kP0.a.R, 0, new C7036rI0(c7286sI0, null), 2);
                break loop0;
            }
            break;
        }
        return c7286sI0;
    }

    public static final InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1, float f, InterfaceC5352kY1 interfaceC5352kY1, boolean z, long j, long j2) {
        return (Float.compare(f, (float) 0) > 0 || z) ? interfaceC0216Cb1.k(new ShadowGraphicsLayerElement(f, interfaceC5352kY1, z, j, j2)) : interfaceC0216Cb1;
    }
}
