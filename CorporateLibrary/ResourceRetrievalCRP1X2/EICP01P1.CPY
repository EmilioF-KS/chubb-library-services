      ******************************************************************
      * COPYBOOK EICP01P1
      * SIZE -   452 - 65132 (VARIABLE)
      *
      * CREATED:        05/06/08
      * DESCRIPTION:    CRP1X2 GET RESOURCE LIST REPLY
      ******************************************************************
       01 CP01P1-MSG-REPLY.
        02 CP01P1-GET-RESOURCE-LIST-REPLY.
           05 CP01P1-ERROR-DATA.
              10 CP01P1-ERR-CODE                    PIC X(10).
              10 CP01P1-ERR-SVRTY-LVL-CODE          PIC X(01).
              10 CP01P1-ERR-DESC                    PIC X(255).
              10 CP01P1-FILLER1                     PIC X(75).
              10 CP01P1-ERR-SRC-ID                  PIC X(50).
              10 CP01P1-FILLER2                     PIC X(75).
           05 CP01P1-REPLY-DATA.
              10 CP01P1-RESOURCE-CNT                PIC 9(04).
              10 CP01P1-RESOURCE OCCURS 60 TIMES
                                DEPENDING ON CP01P1-RESOURCE-CNT
                                INDEXED BY X-CP01P1-RESOURCE.
                 15 CP01P1-BRANCH.
                    20 CP01P1-BRANCH-NAME           PIC X(30).
                    20 CP01P1-BRANCH-ABBR           PIC X(03).
                    20 CP01P1-BRANCH-NO             PIC X(04).
                    20 CP01P1-BRANCH-CODE           PIC X(02).
                 15 CP01P1-DEPARTMENT.
                    20 CP01P1-DEPT-NAME             PIC X(30).
                    20 CP01P1-DEPT-ABBR             PIC X(03).
                    20 CP01P1-DEPT-NO               PIC X(06).
                 15 CP01P1-GIVEN-NAME               PIC X(30).
                 15 CP01P1-MIDDLE-INITIAL           PIC X(01).
                 15 CP01P1-SURNAME                  PIC X(30).
                 15 CP01P1-NAME-SUFFIX              PIC X(15).
                 15 CP01P1-CP-NO                    PIC X(12).
                 15 CP01P1-RACF-ID                  PIC X(08).
                 15 CP01P1-EMAIL-ADDR               PIC X(256).
                 15 CP01P1-PHONE-NO                 PIC X(40).
                 15 CP01P1-FAX-NO                   PIC X(40).
                 15 CP01P1-CELL-PHONE-NO            PIC X(40).
                 15 CP01P1-PAGER-NO                 PIC X(70).
                 15 CP01P1-MANAGER-NAME             PIC X(100).
                 15 CP01P1-SECTION-CODE             PIC X(02).
                 15 CP01P1-SECTION-NAME             PIC X(30).
                 15 CP01P1-COST-CENTER-CODE         PIC X(06).
                 15 CP01P1-COST-CENTER-NAME         PIC X(30).
                 15 CP01P1-LOCATION-CODE            PIC X(10).
                 15 CP01P1-LOCATION-NAME            PIC X(30).
                 15 CP01P1-FILLER3                  PIC X(250).
