package com.library.taskmanagerbackend.util;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Pagination {
    private int page;
    private int pageSize;
    private int total;
    private int totalPages;
}
