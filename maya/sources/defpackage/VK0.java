package defpackage;

/* loaded from: classes.dex */
public final class VK0 implements InterfaceC4799iL0 {
    public final C0018Ae a;
    public final boolean b;

    public VK0(C0018Ae c0018Ae, boolean z) {
        this.a = c0018Ae;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VK0)) {
            return false;
        }
        VK0 vk0 = (VK0) obj;
        return TX2.b(this.a, vk0.a) && this.b == vk0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BackedOut(archive=" + this.a + ", notified=" + this.b + ")";
    }
}
