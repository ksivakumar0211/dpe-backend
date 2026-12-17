package in.gov.vocport.dto;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@SqlResultSetMapping(
        name = "eirDto",
        classes = @ConstructorResult(
                targetClass = EirDto.class,
                columns = {
                        @ColumnResult(name = "voyage_no",type = String.class),
                        @ColumnResult(name = "container_no", type = String.class),
                        @ColumnResult(name = "vehicle_no", type = String.class),
                        @ColumnResult(name = "eir", type = String.class),
                        @ColumnResult(name = "loading_status", type = String.class),
                        @ColumnResult(name = "container_size", type = Long.class),
                        @ColumnResult(name = "destination_port", type = String.class),
                        @ColumnResult(name = "foreign_coastal_flag", type = String.class),
                        @ColumnResult(name = "imp_exp_trns", type = String.class)
                }
        )
)
public class EirDto {
    private String voyageNo;
    private String containerNo;
    private String vehicleNo;
    @Id
    private String eir;
    private String loadingStatus;
    private Long containerSize;
    private String destinationPort;
    private String foreignCoastalFlag;
    private String impExpTrans;
}
