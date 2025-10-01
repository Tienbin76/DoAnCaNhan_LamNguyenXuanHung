package bida.model;

public class table {
    private String tableId;
    private String status; // "Trống", "Đang chơi"

    public table(String tableId){
        this.tableId = tableId;
        this.status = "Trống";
    }

    public String getTableId(){ return tableId; }
    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status = status; }
}
