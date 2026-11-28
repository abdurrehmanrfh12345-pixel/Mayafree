package defpackage;

import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: qT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6832qT1 {
    public static final AtomicInteger a = new AtomicInteger(0);

    public static final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new ClearAndSetSemanticsElement(interfaceC0543Ff0));
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return interfaceC0216Cb1.k(new AppendedSemanticsElement(interfaceC0543Ff0, z));
    }
}
