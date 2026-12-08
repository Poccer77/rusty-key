#![feature(stmt_expr_attributes)]
#![feature(proc_macro_hygiene)]

use rml_contracts::*;

pub struct TestStruct {
    truth: bool,
}

impl TestStruct {

    #[spec {
    ensures(result)
}]
    #[pure]
    fn foo() -> bool {
        true
    }
}

pub fn bar() -> bool {
    TestStruct::foo()
}
