#![feature(stmt_expr_attributes)]
#![feature(proc_macro_hygiene)]

use rml_contracts::*;

#[spec {
    ensures(result)
}]
#[pure]
pub fn foo() -> bool {
    true
}
