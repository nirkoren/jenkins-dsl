import groovy.json.JsonSlurper

def reposJSON = new JsonSlurper().parseText(readFileFromWorkspace('repos.json'))

reposJSON.repos.each {
    createPipeline(it)
}

void createPipeline(it) {

    def jobname = it.jobname
    def gitrepo = it.gitrepo
    def desc = it.description
    pipelineJob(jobname) {
        description(desc)
        if (!jobname.equals("HelloGit-2")) {
            parameters {
                choiceParam('Gender', ['Female (default)', 'Male', 'Not sure'])
            }
        }
        if (jobname.equals("HelloGit-3")) {
            parameters {
                choiceParam('git3', ['Female (default)', 'Male', 'Not sure'])
            }
        }

        triggers {
            scm('* * * * *')
        }
        definition {
            cpsScm {
                scm {
                    git {
                        remote {
                            url(gitrepo)
                        }
                    }
                }
            }
        }
    }
}
