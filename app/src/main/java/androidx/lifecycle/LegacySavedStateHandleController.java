package androidx.lifecycle;

import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.f;
import androidx.savedstate.a;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class LegacySavedStateHandleController {

    /* renamed from: a, reason: collision with root package name */
    public static final LegacySavedStateHandleController f3207a = new LegacySavedStateHandleController();

    public static final class a implements a.InterfaceC0044a {
        @Override // androidx.savedstate.a.InterfaceC0044a
        public void a(O.d dVar) throws NoSuchMethodException, SecurityException {
            B0.i.e(dVar, "owner");
            if (!(dVar instanceof B)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            A aC0 = ((B) dVar).C0();
            androidx.savedstate.a aVarC = dVar.C();
            Iterator it = aC0.c().iterator();
            while (it.hasNext()) {
                x xVarB = aC0.b((String) it.next());
                B0.i.b(xVarB);
                LegacySavedStateHandleController.a(xVarB, aVarC, dVar.S0());
            }
            if (aC0.c().isEmpty()) {
                return;
            }
            aVarC.i(a.class);
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void a(x xVar, androidx.savedstate.a aVar, f fVar) throws NoSuchMethodException, SecurityException {
        B0.i.e(xVar, "viewModel");
        B0.i.e(aVar, "registry");
        B0.i.e(fVar, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) xVar.c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.i()) {
            return;
        }
        savedStateHandleController.h(aVar, fVar);
        f3207a.b(aVar, fVar);
    }

    private final void b(final androidx.savedstate.a aVar, final f fVar) throws NoSuchMethodException, SecurityException {
        f.b bVarB = fVar.b();
        if (bVarB == f.b.INITIALIZED || bVarB.d(f.b.STARTED)) {
            aVar.i(a.class);
        } else {
            fVar.a(new i() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.i
                public void d(k kVar, f.a aVar2) throws NoSuchMethodException, SecurityException {
                    B0.i.e(kVar, "source");
                    B0.i.e(aVar2, "event");
                    if (aVar2 == f.a.ON_START) {
                        fVar.c(this);
                        aVar.i(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        }
    }
}
