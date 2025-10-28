      ******************************************************************
      * COPYBOOK EICP01P2
      * SIZE -   470 - 11460 (VARIABLE)
      *
      * CREATED:        10/28/2008
      * SERVICE:        CRP1X2 ICC RESOURCE RETRIEVAL
      * OPERATION:      GetAssignedResourceForPolicy
      ******************************************************************
       01 CP01P2-MSG-REPLY.
        02 CP01P2-GET-ASGN-RSRC-REPLY.
           05 CP01P2-ERROR-DATA.
              10 CP01P2-ERR-CODE                    PIC X(10).
              10 CP01P2-ERR-SVRTY-LVL-CODE          PIC X(01).
              10 CP01P2-ERR-DESC                    PIC X(255).
              10 CP01P2-FILLER1                     PIC X(75).
              10 CP01P2-ERR-SRC-ID                  PIC X(50).
              10 CP01P2-FILLER2                     PIC X(75).
           05 CP01P2-REPLY-DATA.
              10 CP01P2-ASGN-RSRC-CNT               PIC 9(04).
              10 CP01P2-ASGN-RSRC OCCURS 10 TIMES
                                DEPENDING ON CP01P2-ASGN-RSRC-CNT
                                INDEXED BY X-CP01P2-ASGN-RSRC.
                 15 CP01P2-BRANCH.
                    20 CP01P2-BRANCH-NAME           PIC X(30).
                    20 CP01P2-BRANCH-ABBR           PIC X(03).
                    20 CP01P2-BRANCH-NO             PIC X(04).
                    20 CP01P2-BRANCH-CODE           PIC X(02).
                 15 CP01P2-DEPARTMENT.
                    20 CP01P2-DEPT-NAME             PIC X(30).
                    20 CP01P2-DEPT-ABBR             PIC X(03).
                    20 CP01P2-DEPT-NO               PIC X(06).
                 15 CP01P2-GIVEN-NAME               PIC X(30).
                 15 CP01P2-MIDDLE-INITIAL           PIC X(01).
                 15 CP01P2-SURNAME                  PIC X(30).
                 15 CP01P2-NAME-SUFFIX              PIC X(15).
                 15 CP01P2-CP-NO                    PIC X(12).
                 15 CP01P2-RACF-ID                  PIC X(08).
                 15 CP01P2-EMAIL-ADDR               PIC X(256).
                 15 CP01P2-PHONE-NO                 PIC X(40).
                 15 CP01P2-FAX-NO                   PIC X(40).
                 15 CP01P2-CELL-PHONE-NO            PIC X(40).
                 15 CP01P2-PAGER-NO                 PIC X(70).
                 15 CP01P2-MANAGER-NAME             PIC X(100).
                 15 CP01P2-SECTION-CODE             PIC X(02).
                 15 CP01P2-SECTION-NAME             PIC X(30).
                 15 CP01P2-COST-CENTER-CODE         PIC X(06).
                 15 CP01P2-COST-CENTER-NAME         PIC X(30).
                 15 CP01P2-LOCATION-CODE            PIC X(10).
                 15 CP01P2-LOCATION-NAME            PIC X(30).
                 15 CP01P2-OFFRG-NO                 PIC X(12).
                 15 CP01P2-CP-ROLE-CODE             PIC X(04).
                 15 CP01P2-CP-ROLE-ABBR             PIC X(05).
                 15 CP01P2-FILLER3                  PIC X(250).
