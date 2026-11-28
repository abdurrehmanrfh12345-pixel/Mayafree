package defpackage;

import java.util.Collections;

/* renamed from: zT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9081zT1 {
    public static final /* synthetic */ WA0[] a;

    static {
        C0328Dd1 c0328Dd1 = new C0328Dd1("stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;");
        AbstractC5784mH1.a.getClass();
        a = new WA0[]{c0328Dd1, new C0328Dd1("progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;"), new C0328Dd1("paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"), new C0328Dd1("liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C0328Dd1("focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C0328Dd1("isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C0328Dd1("isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C0328Dd1("contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;"), new C0328Dd1("contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C0328Dd1("traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F"), new C0328Dd1("horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"), new C0328Dd1("verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"), new C0328Dd1("role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C0328Dd1("testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"), new C0328Dd1("textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"), new C0328Dd1("isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C0328Dd1("editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"), new C0328Dd1("textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J"), new C0328Dd1("imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C0328Dd1("selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C0328Dd1("collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;"), new C0328Dd1("collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;"), new C0328Dd1("toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;"), new C0328Dd1("isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C0328Dd1("maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C0328Dd1("customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;")};
        AT1 at1 = C8581xT1.a;
        AT1 at12 = AbstractC6082nT1.a;
    }

    public static final AT1 a(String str) {
        AT1 at1 = new AT1(str);
        at1.c = true;
        return at1;
    }

    public static final AT1 b(String str, InterfaceC0959Jf0 interfaceC0959Jf0) {
        return new AT1(str, true, interfaceC0959Jf0);
    }

    public static void c(C6332oT1 c6332oT1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        c6332oT1.f(AbstractC6082nT1.a, new I0(null, interfaceC0543Ff0));
    }

    public static final void d(C6332oT1 c6332oT1) {
        AT1 at1 = C8581xT1.a;
        c6332oT1.f(C8581xT1.h, C0589Fq2.a);
    }

    public static final void e(C6332oT1 c6332oT1, String str) {
        AT1 at1 = C8581xT1.a;
        c6332oT1.f(C8581xT1.a, Collections.singletonList(str));
    }

    public static final void f(C6332oT1 c6332oT1, int i) {
        AT1 at1 = C8581xT1.s;
        WA0 wa0 = a[12];
        at1.a(c6332oT1, new JL1(i));
    }

    public static final void g(C6332oT1 c6332oT1) {
        AT1 at1 = C8581xT1.l;
        WA0 wa0 = a[6];
        at1.a(c6332oT1, Boolean.TRUE);
    }
}
