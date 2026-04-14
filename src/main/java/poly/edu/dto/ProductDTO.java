package poly.edu.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private Long id;
    private String name;
    private Double price;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date date;

    private Long categoryId;
    private String categoryName;
}