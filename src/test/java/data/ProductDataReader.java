package data;

import com.poiji.bind.Poiji;
import models.ItemProduct;

import java.io.File;
import java.util.List;

public class ProductDataReader {
    private static final String excelPath = "src/test/resources/data/dataExcel.xlsx";

    public static List<ItemProduct> leerListaProductoExcel() {
        return Poiji.fromExcel(new File(excelPath), ItemProduct.class);
    }

}
