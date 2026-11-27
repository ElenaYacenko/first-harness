# Source from the repository root: . config/env.sh
# Exports JENKINS_*, GITLAB_*, ALLURE_*, GH_TOKEN, SELENOID_REMOTE_URL and SELENOID_WS_URL
# from config/credentials.yaml for tools/*.sh and CI-related work.
# check-access --export feeds this file; its status is propagated, never swallowed.
_te_exports="$(sh tools/check-access.sh --export)"
_te_status=$?
[ "$_te_status" -eq 0 ] && eval "$_te_exports"
unset _te_exports
return "$_te_status" 2>/dev/null || exit "$_te_status"
