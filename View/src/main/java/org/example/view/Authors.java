package org.example.view;

import java.util.ListResourceBundle;

public class Authors extends ListResourceBundle {
    @Override
    protected Object[][] getContents() {
        return new Object[][]{
                {"authors", new String[]{"Wiktor Pankanin", "Pawel Rajnert"}},
                {"authors_pl", new String[]{"Wiktor Pankanin", "Paweł Rajnert"}}
        };
    }
}
