/* This file is part of KeY - https://key-project.org
 * KeY is licensed under the GNU General Public License Version 2, 
 * or (at your option) any later version.
 * SPDX-License-Identifier: GPL-2.0-or-later */
package org.key_project.rusty.parser.hir.item;

import org.key_project.rusty.parser.hir.DefId;
import org.key_project.rusty.parser.hir.HirAdapter;

import org.jspecify.annotations.Nullable;
import org.key_project.rusty.parser.hir.Ident;
import org.key_project.rusty.parser.hir.hirty.HirTy;
import org.key_project.rusty.parser.hir.ty.Ty;

public interface ImplItemKind{

    record Fn(FnSig sig, Body body) implements ImplItemKind {
    }

    record Const(Ident ident, HirTy ty, Body body) implements ImplItemKind {
    }

    record Type(Ty ty) implements ImplItemKind {
    }

    class Adapter extends HirAdapter<ImplItemKind> {

        @Override
        public @Nullable Class<? extends ImplItemKind> getType(String tag) {
            return switch (tag) {
                case "Fn" -> Fn.class;
                case "Const" -> Const.class;
                case "Type" -> Type.class;
                default -> null;
            };
        }

    }

}
