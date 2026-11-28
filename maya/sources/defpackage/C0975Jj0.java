package defpackage;

import java.text.BreakIterator;

/* renamed from: Jj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0975Jj0 extends RS2 {
    public final BreakIterator N;

    public C0975Jj0(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.N = characterInstance;
    }

    @Override // defpackage.RS2
    public final int g(int i) {
        return this.N.following(i);
    }

    @Override // defpackage.RS2
    public final int i(int i) {
        return this.N.preceding(i);
    }
}
