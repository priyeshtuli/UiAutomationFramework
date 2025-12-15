package MainPagePkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.io.IOException;

public class Table extends PageClass {


    private WebElement row;
    private int rowNum;
    private int rowCount;
    private WebElement col;
    private int colNum;

    private WebElement cell;

    private WebElement table;

    public Table() throws IOException {
    }

    public int getTotalRows(int rowNum) {
        rowCount = table.findElements(By.cssSelector("t")).size();
        return rowCount;
    }

    public int getRowNum() {
        return rowNum;
    }

    public int getColNum() {
        return colNum;
    }

    public WebElement getCell() {
        return cell;
    }

    public WebElement getTable() {
        return table;
    }

    public WebElement getRow(int row) {
        this.rowNum = row;
        this.row = table.findElement(By.xpath("//tr["+row+"]" ));
        return this.row;
    }

    public WebElement getCol(int colNum) {
        this.colNum = colNum;
        this.col = this.row.findElement(By.xpath("//td["+colNum+"]" ));
        return col;
    }

    public WebElement getCellByXpath(String tableName, int rowNum, int colNum) {
        driver.findElement(By.xpath("//table[@name="+tableName+"]//tr["+rowNum+"]//td["+colNum+"]")).click();
        return cell;
    }

    public int getColNumber(String headerTitle) {

     return 0;
    }

}
