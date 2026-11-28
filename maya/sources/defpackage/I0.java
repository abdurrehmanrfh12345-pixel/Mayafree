package defpackage;

/* loaded from: classes.dex */
public final class I0 {
    public final String a;
    public final InterfaceC0751Hf0 b;

    public I0(String str, InterfaceC0751Hf0 interfaceC0751Hf0) {
        this.a = str;
        this.b = interfaceC0751Hf0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I0)) {
            return false;
        }
        I0 i0 = (I0) obj;
        return TX2.b(this.a, i0.a) && TX2.b(this.b, i0.b);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC0751Hf0 interfaceC0751Hf0 = this.b;
        return hashCode + (interfaceC0751Hf0 != null ? interfaceC0751Hf0.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.a + ", action=" + this.b + ')';
    }
}
