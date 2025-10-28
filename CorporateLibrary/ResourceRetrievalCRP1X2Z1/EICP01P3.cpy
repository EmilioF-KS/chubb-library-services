      ******************************************************************
      * COPYBOOK EICP01P3
      * SIZE -   470 - 65150 (VARIABLE)
      *
      * CREATED:        10/06/08
      * SERVICE:        CRP1X2 ICC RESOURCE RETRIEVAL
      * OPERATION:      GetResourceList1X2Z1
      ******************************************************************
       01 CP01P3-MSG-REPLY.
        02 CP01P3-GET-RESOURCE-LIST-REPLY.
           05 CP01P3-ERROR-DATA.
              10 CP01P3-ERR-CODE                    PIC X(10).
              10 CP01P3-ERR-SVRTY-LVL-CODE          PIC X(01).
              10 CP01P3-ERR-DESC                    PIC X(255).
              10 CP01P3-FILLER1                     PIC X(75).
              10 CP01P3-ERR-SRC-ID                  PIC X(50).
              10 CP01P3-FILLER2                     PIC X(75).
           05 CP01P3-REPLY-DATA.
              10 CP01P3-RESOURCE-CNT                PIC 9(04).
              10 CP01P3-RESOURCE OCCURS 60 TIMES
                                DEPENDING ON CP01P3-RESOURCE-CNT
                                INDEXED BY X-CP01P3-RESOURCE.
                 15 CP01P3-BRANCH.
                    20 CP01P3-BRANCH-NAME           PIC X(30).
                    20 CP01P3-BRANCH-ABBR           PIC X(03).
                    20 CP01P3-BRANCH-NO             PIC X(04).
                    20 CP01P3-BRANCH-CODE           PIC X(02).
                 15 CP01P3-DEPARTMENT.
                    20 CP01P3-DEPT-NAME             PIC X(30).
                    20 CP01P3-DEPT-ABBR             PIC X(03).
                    20 CP01P3-DEPT-NO               PIC X(06).
                 15 CP01P3-GIVEN-NAME               PIC X(30).
                 15 CP01P3-MIDDLE-INITIAL           PIC X(01).
                 15 CP01P3-SURNAME                  PIC X(30).
                 15 CP01P3-NAME-SUFFIX              PIC X(15).
                 15 CP01P3-CP-NO                    PIC X(12).
                 15 CP01P3-RACF-ID                  PIC X(08).
                 15 CP01P3-EMAIL-ADDR               PIC X(256).
                 15 CP01P3-PHONE-NO                 PIC X(40).
                 15 CP01P3-FAX-NO                   PIC X(40).
                 15 CP01P3-CELL-PHONE-NO            PIC X(40).
                 15 CP01P3-PAGER-NO                 PIC X(70).
                 15 CP01P3-MANAGER-NAME             PIC X(100).
                 15 CP01P3-SECTION-CODE             PIC X(02).
                 15 CP01P3-SECTION-NAME             PIC X(30).
                 15 CP01P3-COST-CENTER-CODE         PIC X(06).
                 15 CP01P3-COST-CENTER-NAME         PIC X(30).
                 15 CP01P3-LOCATION-CODE            PIC X(10).
                 15 CP01P3-LOCATION-NAME            PIC X(30).
                 15 CP01P3-FILLER3                  PIC X(250).
